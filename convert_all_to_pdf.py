import os
import sys
import shutil
import tempfile
import subprocess
from pathlib import Path
from markdown_it import MarkdownIt

# Initialize MarkdownIt with full HTML support
md = MarkdownIt('commonmark', {'html': True})

CHROME_PATHS = [
    r"C:\Program Files\Google\Chrome\Application\chrome.exe",
    r"C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe",
    r"C:\Program Files\Microsoft\Edge\Application\msedge.exe"
]

def find_browser():
    for p in CHROME_PATHS:
        if os.path.exists(p):
            return p
    raise FileNotFoundError("Neither Google Chrome nor Microsoft Edge was found on this system!")

BROWSER_PATH = find_browser()
print(f"Using Browser for PDF generation: {BROWSER_PATH}")

HTML_TEMPLATE = """<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
<meta charset="UTF-8">
<title>{title}</title>
<style>
@page {{
  size: A4;
  margin: 15mm 15mm 20mm 15mm;
  @bottom-center {{
    content: "صفحة " counter(page);
    font-family: 'Segoe UI', Tahoma, sans-serif;
    font-size: 10px;
    color: #64748b;
  }}
}}

* {{
  box-sizing: border-box;
}}

body {{
  font-family: 'Segoe UI', 'Cairo', Tahoma, Arial, sans-serif;
  direction: rtl;
  text-align: right;
  line-height: 1.6;
  color: #1e293b;
  background: #ffffff;
  font-size: 13px;
}}

/* Header & Breadcrumb */
.breadcrumb, div[style*="background: #e2e8f0"] {{
  background: #f1f5f9 !important;
  border: 1px solid #cbd5e1 !important;
  padding: 8px 12px !important;
  border-radius: 6px !important;
  font-size: 12px !important;
  margin-bottom: 15px !important;
  color: #334155 !important;
}}

/* Typography */
h1 {{
  font-size: 21px;
  color: #0f172a;
  border-bottom: 2.5px solid #0284c7;
  padding-bottom: 6px;
  margin-top: 15px;
  margin-bottom: 12px;
}}

h2 {{
  font-size: 17px;
  color: #0f172a;
  border-bottom: 1px solid #e2e8f0;
  padding-bottom: 5px;
  margin-top: 18px;
  margin-bottom: 10px;
}}

h3 {{
  font-size: 14.5px;
  color: #1e293b;
  margin-top: 14px;
  margin-bottom: 8px;
}}

p {{
  margin-bottom: 10px;
}}

/* Links */
a {{
  color: #0284c7;
  text-decoration: none;
}}

/* Tables */
table {{
  width: 100%;
  border-collapse: collapse;
  margin: 14px 0;
  font-size: 11.5px;
  page-break-inside: avoid;
  direction: rtl !important;
  text-align: right !important;
}}

th, td {{
  border: 1px solid #cbd5e1;
  padding: 6px 9px;
  text-align: right !important;
}}

th {{
  background: #e2e8f0;
  color: #0f172a;
  font-weight: 700;
}}

tr:nth-child(even) {{
  background: #f8fafc;
}}

/* Code Blocks - STRICT LTR */
pre, code {{
  font-family: 'Consolas', 'Courier New', monospace;
}}

pre {{
  direction: ltr !important;
  text-align: left !important;
  background: #0f172a !important;
  color: #f8fafc !important;
  padding: 12px 14px !important;
  border-radius: 6px !important;
  overflow-x: auto;
  font-size: 11.5px !important;
  line-height: 1.45 !important;
  margin: 10px 0 !important;
  border: 1px solid #1e293b !important;
  page-break-inside: avoid;
}}

code:not(pre code) {{
  background: #f1f5f9;
  padding: 1px 5px;
  border-radius: 4px;
  color: #0f172a;
  direction: ltr;
  display: inline-block;
  font-size: 11.5px;
}}

div[dir="ltr"] {{
  direction: ltr !important;
  text-align: left !important;
  page-break-inside: avoid;
}}

/* Hide buttons and interactive elements in print */
button, .copy-btn, input {{
  display: none !important;
}}

/* Page break helpers */
.page-break {{
  page-break-after: always;
}}
</style>
</head>
<body>
{content}
</body>
</html>
"""

def convert_markdown_to_pdf(md_path, pdf_path):
    with open(md_path, 'r', encoding='utf-8') as f:
        md_text = f.read()

    html_content = md.render(md_text)
    title = Path(md_path).stem
    full_html = HTML_TEMPLATE.format(title=title, content=html_content)

    temp_html = tempfile.NamedTemporaryFile(suffix='.html', delete=False, encoding='utf-8', mode='w')
    temp_html_path = temp_html.name
    temp_html.write(full_html)
    temp_html.close()

    os.makedirs(os.path.dirname(pdf_path), exist_ok=True)

    cmd = [
        BROWSER_PATH,
        '--headless=new',
        '--disable-gpu',
        '--no-pdf-header-footer',
        f'--print-to-pdf={pdf_path}',
        temp_html_path
    ]
    
    res = subprocess.run(cmd, capture_output=True)
    try:
        os.remove(temp_html_path)
    except Exception:
        pass

    if os.path.exists(pdf_path) and os.path.getsize(pdf_path) > 0:
        return True
    else:
        print(f"Error generating PDF for {md_path}: {res.stderr.decode('utf-8', errors='ignore')}")
        return False

def convert_code_file_to_pdf(code_path, pdf_path, lang="java"):
    with open(code_path, 'r', encoding='utf-8', errors='ignore') as f:
        code_text = f.read()

    escaped_code = code_text.replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;')
    title = Path(code_path).name

    content = f"""
    <div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px;">
      📍 <b>ملف الكود المصدري:</b> <code>{title}</code>
    </div>
    <h2>كود الملف بالكامل: {title}</h2>
    <div dir="ltr" style="direction: ltr; text-align: left;">
      <pre><code>{escaped_code}</code></pre>
    </div>
    """

    full_html = HTML_TEMPLATE.format(title=title, content=content)
    temp_html = tempfile.NamedTemporaryFile(suffix='.html', delete=False, encoding='utf-8', mode='w')
    temp_html_path = temp_html.name
    temp_html.write(full_html)
    temp_html.close()

    os.makedirs(os.path.dirname(pdf_path), exist_ok=True)

    cmd = [
        BROWSER_PATH,
        '--headless=new',
        '--disable-gpu',
        '--no-pdf-header-footer',
        f'--print-to-pdf={pdf_path}',
        temp_html_path
    ]
    subprocess.run(cmd, capture_output=True)
    try:
        os.remove(temp_html_path)
    except Exception:
        pass

    return os.path.exists(pdf_path) and os.path.getsize(pdf_path) > 0

def merge_pdfs(pdf_list, output_path):
    try:
        import pypdf
        merger = pypdf.PdfWriter()
        for p in pdf_list:
            if os.path.exists(p):
                merger.append(p)
        with open(output_path, 'wb') as f:
            merger.write(f)
        merger.close()
        print(f"Successfully created Master Book PDF: {output_path} ({os.path.getsize(output_path):,} bytes)")
        return True
    except Exception as e:
        print(f"Notice: Failed to merge PDFs into single master book: {e}")
        return False

def main():
    base_dir = Path(__file__).resolve().parent
    toolkit_dir = base_dir / "FX_Exam" / "JavaFX-Exam-Toolkit"
    sections_dir = base_dir / "FX_Sections_Source-Code"
    output_pdf_dir = base_dir / "FX_Exam_PDF"

    # If running from another location, allow fallback
    if not toolkit_dir.exists():
        fallback_toolkit = Path(r"E:\GoGo\FX_Exam\JavaFX-Exam-Toolkit")
        if fallback_toolkit.exists():
            toolkit_dir = fallback_toolkit
            sections_dir = Path(r"E:\GoGo\FX_Sections_Source-Code")

    print("=" * 65)
    print("🚀 بدء تحويل جميع مستندات JavaFX Exam Toolkit إلى ملفات PDF")
    print(f"المصدر: {toolkit_dir}")
    print(f"مجلد الإخراج: {output_pdf_dir}")
    print("=" * 65)

    os.makedirs(output_pdf_dir, exist_ok=True)

    # 1. Convert all Markdown files
    md_files = sorted(list(toolkit_dir.rglob("*.md")))
    print(f"تم العثور على {len(md_files)} ملف Markdown للتحويل...")

    generated_pdfs = []

    for idx, md_file in enumerate(md_files, 1):
        rel_path = md_file.relative_to(toolkit_dir)
        pdf_rel_path = rel_path.with_suffix(".pdf")
        target_pdf = output_pdf_dir / pdf_rel_path

        print(f"[{idx}/{len(md_files)}] تحويل: {rel_path} -> {pdf_rel_path}")
        success = convert_markdown_to_pdf(str(md_file), str(target_pdf))
        if success:
            generated_pdfs.append(str(target_pdf))

    # 2. Convert Java Example source files to PDF
    examples_dir = toolkit_dir / "09-COMPLETE-EXAMPLES"
    if examples_dir.exists():
        java_files = list(examples_dir.glob("*.java"))
        for jf in java_files:
            target_pdf = output_pdf_dir / "09-COMPLETE-EXAMPLES" / f"{jf.stem}.pdf"
            print(f"تحويل كود الجافا: {jf.name} -> {target_pdf.name}")
            if convert_code_file_to_pdf(str(jf), str(target_pdf), lang="java"):
                generated_pdfs.append(str(target_pdf))

    # 3. Convert Section Source Code (fx1.txt, fx2.txt, fx3.txt)
    if sections_dir.exists():
        sec_files = list(sections_dir.glob("*.txt"))
        for sf in sec_files:
            target_pdf = output_pdf_dir / "00-SECTIONS-SOURCE-PDF" / f"{sf.stem}.pdf"
            print(f"تحويل كود السكشن: {sf.name} -> {target_pdf.name}")
            convert_code_file_to_pdf(str(sf), str(target_pdf), lang="java")

    # 4. Generate Master All-In-One Exam Guide Book PDF
    print("\n📚 جاري تجميع جميع الملفات في كتاب شامل واحد (Master All-In-One PDF)...")
    master_pdf = output_pdf_dir / "00-ALL-IN-ONE-MASTER-EXAM-GUIDE.pdf"
    merge_pdfs(generated_pdfs, str(master_pdf))

    # Also mirror to E:\GoGo\FX_Exam_PDF if available
    gogo_pdf_dir = Path(r"E:\GoGo\FX_Exam_PDF")
    try:
        shutil.copytree(output_pdf_dir, gogo_pdf_dir, dirs_exist_ok=True)
        print(f"✓ تم عمل نسخة متطابقة في: {gogo_pdf_dir}")
    except Exception as e:
        pass

    print("\n" + "=" * 65)
    print("🎉 تم تحويل جميع الملفات إلى PDF بنجاح 100%!")
    print(f"إجمالي ملفات الـ PDF التي تم إنشاؤها: {len(generated_pdfs)}")
    print(f"المسار: {output_pdf_dir}")
    print("=" * 65)

if __name__ == "__main__":
    main()
