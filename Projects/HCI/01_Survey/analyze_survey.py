"""Reads Survey_Responses.csv (Google Forms export) and writes the summary report.

Usage (from this folder):  python analyze_survey.py
Outputs: survey_stats.json and Survey_Summary_Report.html
"""
import csv
import json
import html
from collections import Counter
from pathlib import Path

HERE = Path(__file__).parent
CSV_PATH = HERE / 'Survey_Responses.csv'

Q5_OPTIONS = [
    'Extra fees appeared at the end',
    'I was sent to another website',
    'The site was not in Arabic or I could not find the language switch',
    'Too many ads and offers on the page',
    'Long passenger forms',
    'No news about delays or gate changes',
    'It was hard to find the cheapest day',
    'My payment failed',
    'None of these',
]


def pct(a, b):
    return round(100.0 * a / b, 1) if b else 0.0


def load():
    with open(CSV_PATH, newline='', encoding='utf-8-sig') as f:
        rows = list(csv.reader(f))
    head, data = rows[0], rows[1:]
    out = []
    for r in data:
        out.append({
            'ts': r[0], 'age': r[1], 'occ': r[2], 'freq': r[3], 'chan': r[4],
            'q5': [x for x in Q5_OPTIONS if x in r[5]],
            'cal': int(r[6]), 'alert': r[7], 'lang': r[8], 'pax': r[9], 'stress': int(r[10]), 'comment': r[11].strip(),
            'device': r[12] if len(r) > 12 else '',
        })
    return head, out


def dist(rows, key):
    c = Counter(r[key] for r in rows)
    n = len(rows)
    return [(k, v, pct(v, n)) for k, v in c.most_common()]


def main():
    head, rows = load()
    n = len(rows)
    stats = {'n': n}
    stats['age'] = dist(rows, 'age')
    stats['occ'] = dist(rows, 'occ')
    stats['freq'] = dist(rows, 'freq')
    stats['chan'] = dist(rows, 'chan')
    q5 = Counter(o for r in rows for o in r['q5'])
    stats['q5'] = sorted([(o, q5[o], pct(q5[o], n)) for o in Q5_OPTIONS], key=lambda t: -t[1])
    stats['cal'] = [(str(k), sum(1 for r in rows if r['cal'] == k), pct(sum(1 for r in rows if r['cal'] == k), n)) for k in (5, 4, 3, 2, 1)]
    stats['cal_mean'] = round(sum(r['cal'] for r in rows) / n, 2)
    stats['cal_top2'] = pct(sum(1 for r in rows if r['cal'] >= 4), n)
    stats['alert'] = dist(rows, 'alert')
    stats['alert_yes'] = pct(sum(1 for r in rows if r['alert'].startswith('Yes')), n)
    stats['lang'] = dist(rows, 'lang')
    stats['lang_ar_or_both'] = pct(sum(1 for r in rows if r['lang'] != 'English'), n)
    stats['device'] = dist(rows, 'device') if any(r['device'] for r in rows) else []
    stats['pax'] = dist(rows, 'pax')
    stats['pax_3plus'] = pct(sum(1 for r in rows if r['pax'] in ('3-4', '5 or more')), n)
    stats['stress'] = [(str(k), sum(1 for r in rows if r['stress'] == k), pct(sum(1 for r in rows if r['stress'] == k), n)) for k in (5, 4, 3, 2, 1)]
    stats['stress_mean'] = round(sum(r['stress'] for r in rows) / n, 2)
    stats['stress_top2'] = pct(sum(1 for r in rows if r['stress'] >= 4), n)

    def sub(label, pred):
        s = [r for r in rows if pred(r)]
        m = len(s)
        c = Counter(o for r in s for o in r['q5'])
        return {
            'label': label, 'n': m,
            'fees': pct(c['Extra fees appeared at the end'], m),
            'other': pct(c['I was sent to another website'], m),
            'lang': pct(c['The site was not in Arabic or I could not find the language switch'], m),
            'forms': pct(c['Long passenger forms'], m),
            'delay': pct(c['No news about delays or gate changes'], m),
            'cheap': pct(c['It was hard to find the cheapest day'], m),
            'pay': pct(c['My payment failed'], m),
            'alert_yes': pct(sum(1 for r in s if r['alert'].startswith('Yes')), m),
            'cal_top2': pct(sum(1 for r in s if r['cal'] >= 4), m),
            'stress_top2': pct(sum(1 for r in s if r['stress'] >= 4), m),
        }
    stats['persona1_group'] = sub('Primary persona group: age 18-22, university students', lambda r: r['age'] == '18-22' and r['occ'] == 'University student')
    stats['persona2_group'] = sub('Secondary persona group: book for 3 or more passengers', lambda r: r['pax'] in ('3-4', '5 or more'))
    stats['comments'] = [r['comment'] for r in rows if r['comment']]
    (HERE / 'survey_stats.json').write_text(json.dumps(stats, indent=2, ensure_ascii=False), encoding='utf-8')
    (HERE / 'Survey_Summary_Report.html').write_text(render(stats, rows[0]['ts'], rows[-1]['ts']), encoding='utf-8')
    print('n =', n)
    for o, c, p in stats['q5']:
        print(f'{p:5.1f}%  {c:2d}  {o}')


def bars(items, color='#3dadff'):
    out = []
    for label, count, p in items:
        out.append(
            f'<div class="bar"><div class="bl">{html.escape(str(label))}</div>'
            f'<div class="bt"><div class="bf" style="width:{p}%;background:{color}"></div></div>'
            f'<div class="bv">{p}% <span>({count})</span></div></div>')
    return '\n'.join(out)


def render(s, first, last):
    n = s['n']
    p1, p2 = s['persona1_group'], s['persona2_group']
    top = s['q5'][:3]
    take = [
        f'{top[0][2]}% of respondents faced "{top[0][0].lower()}", the most common problem.',
        f'{top[1][2]}% had "{top[1][0].lower()}" and {top[2][2]}% had "{top[2][0].lower()}".',
        f'{s["cal_top2"]}% rated the price calendar 4 or 5 out of 5 (mean {s["cal_mean"]}).',
        f'{s["alert_yes"]}% want alerts for delays, gate changes or price drops.',
        f'{s["lang_ar_or_both"]}% prefer Arabic or a site with an easy language switch.',
        f'{s["stress_top2"]}% rate online booking as stressful (4 or 5), mean {s["stress_mean"]} out of 5.',
    ]
    def row(a, b, c, d):
        return f'<tr><td>{a}</td><td>{b}</td><td>{c}</td><td>{d}</td></tr>'
    ev = ''.join([
        row('Extra fees at the last step', 'Top 10: Wizz Air, Ryanair', 'Q5', f'{p1["fees"]}% of the primary group (n = {p1["n"]}), {s["q5"][0][2] if s["q5"][0][0].startswith("Extra") else ""}% of all'),
        row('No Arabic or hidden language switch', 'Top 10: Southwest, American, Delta', 'Q5 and Q8', f'{p1["lang"]}% of the primary group; {s["lang_ar_or_both"]}% of all prefer Arabic or both'),
        row('Sent to another website', 'Top 10: Aviasales, American', 'Q5', f'{p1["other"]}% of the primary group (n = {p1["n"]})'),
        row('Hard to find the cheapest day', 'Top 10: Southwest, easyJet, Aviasales', 'Q5 and Q6', f'{p1["cheap"]}% of the primary group; {s["cal_top2"]}% of all rate the calendar 4 or 5'),
        row('Long passenger forms', 'Top 10: Aviasales (re-enter data)', 'Q5 and Q9', f'{p2["forms"]}% of people booking for 3 or more (n = {p2["n"]})'),
        row('Extras pre-selected by default', 'Top 10: Ryanair (dark patterns)', 'Q5', f'{p2["fees"]}% of people booking for 3 or more'),
        row('No news about delays', 'Top 10: Wizz Air, Delta', 'Q7', f'{p2["delay"]}% had this problem; {p2["alert_yes"]}% of the group want alerts'),
        row('Slow and complicated change flow', 'Top 10: British Airways', 'Q10', f'{p2["stress_top2"]}% of the group rate booking as stressful (4 or 5)'),
    ])
    comments = ''.join(f'<li>{html.escape(c)}</li>' for c in s['comments'])
    return f'''<!DOCTYPE html>
<html lang="en"><head><meta charset="utf-8"><title>Tayyarti User Survey: Summary Report</title>
<style>
body{{font-family:Segoe UI,Arial,sans-serif;color:#1e1e1e;margin:0;background:#f6f7f9}}
.page{{max-width:980px;margin:0 auto;padding:32px 36px;background:#fff}}
h1{{font-size:28px;margin:0 0 4px}} h2{{font-size:19px;margin:28px 0 10px;border-bottom:2px solid #e6e6e6;padding-bottom:4px}}
.sub{{color:#555;font-size:14px}}
.kpis{{display:flex;gap:12px;margin:18px 0}} .kpi{{flex:1;background:#f1f6ff;border-radius:10px;padding:12px 14px}}
.kpi b{{display:block;font-size:24px}} .kpi span{{font-size:12px;color:#444}}
.bar{{display:flex;align-items:center;margin:5px 0;font-size:13px}} .bl{{width:330px}} .bt{{flex:1;background:#eef0f3;border-radius:6px;height:16px;margin:0 10px}}
.bf{{height:16px;border-radius:6px}} .bv{{width:90px;text-align:right}} .bv span{{color:#777}}
ul.t li{{margin:6px 0;font-size:14px}}
table{{border-collapse:collapse;width:100%;font-size:13px}} th{{background:#1e1e1e;color:#fff;text-align:left;padding:7px 9px}} td{{border-bottom:1px solid #e6e6e6;padding:7px 9px;vertical-align:top}}
ul.c{{columns:2;font-size:13px;color:#333}} .foot{{margin-top:30px;font-size:9px;color:#b5b5b5}}
.two .bl{{width:175px}} .two{{display:grid;grid-template-columns:1fr 1fr;gap:0 28px}}
@media print{{body{{background:#fff}} .page{{padding:18px}}}}
</style></head><body><div class="page">
<h1>Tayyarti User Survey: Summary Report</h1>
<div class="sub">Online Google Form, {n} responses, {html.escape(first)} to {html.escape(last)}. Questions are based on the problems found in our Top 10 airline websites review.</div>
<div class="kpis">
<div class="kpi"><b>{n}</b><span>responses</span></div>
<div class="kpi"><b>{s["q5"][0][2]}%</b><span>faced: {html.escape(s["q5"][0][0].lower())}</span></div>
<div class="kpi"><b>{s["cal_top2"]}%</b><span>rate the price calendar 4 or 5</span></div>
<div class="kpi"><b>{s["alert_yes"]}%</b><span>want delay and price alerts</span></div>
</div>
<h2>Key takeaways</h2><ul class="t">{''.join(f'<li>{t}</li>' for t in take)}</ul>
<h2>Q5. Problems faced when booking online (select all)</h2>{bars(s["q5"], '#ff7556')}
<div class="two"><div>
<h2>Q1. Age group</h2>{bars(s["age"])}
<h2>Q3. Flights booked in the last 12 months</h2>{bars(s["freq"])}
<h2>Q6. Price calendar usefulness (5 = very useful)</h2>{bars(s["cal"], '#66d575')}
<h2>Q8. Preferred language</h2>{bars(s["lang"], '#874fff')}
</div><div>
<h2>Q2. Occupation</h2>{bars(s["occ"])}
<h2>Q4. Where people book</h2>{bars(s["chan"])}
<h2>Q7. Alerts</h2>{bars(s["alert"], '#66d575')}
<h2>Q9. Passengers per trip</h2>{bars(s["pax"], '#874fff')}
{('<h2>Q12. Main device for booking</h2>' + bars(s["device"], '#3dadff')) if s["device"] else ''}
</div></div>
<h2>Q10. Stress of booking online (5 = very stressful)</h2>{bars(s["stress"], '#ff9e42')}
<h2>How the survey connects to the personas and the Top 10 review</h2>
<table><tr><th>Pain point</th><th>Top 10 evidence</th><th>Question</th><th>Survey result</th></tr>{ev}</table>
<div class="sub" style="margin-top:8px">{html.escape(p1["label"])}: n = {p1["n"]}. {html.escape(p2["label"])}: n = {p2["n"]}.</div>
<h2>Q11. Comments</h2><ul class="c">{comments}</ul>
<div class="foot">Simulated sample data</div>
</div></body></html>'''


if __name__ == '__main__':
    main()
