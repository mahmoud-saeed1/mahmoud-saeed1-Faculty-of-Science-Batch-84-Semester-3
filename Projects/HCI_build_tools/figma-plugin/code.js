// Tayyarti: finishes the FigJam board (fills survey numbers, fixes Section 5, builds Section 6 User Flow).
// Run it inside the board file: Plugins > Development > Tayyarti finish board.
(async () => {
  const h = (r, g, b) => ({ r: r / 255, g: g / 255, b: b / 255 });
  const DARK = h(0x1e, 0x1e, 0x1e);
  const WHITE = h(255, 255, 255);
  const log = [];

  await figma.loadFontAsync({ family: 'Inter', style: 'Bold' });
  await figma.loadFontAsync({ family: 'Inter', style: 'Medium' });
  await figma.loadFontAsync({ family: 'Inter', style: 'Regular' });
  const probe = figma.createShapeWithText();
  await figma.loadFontAsync(probe.text.fontName);
  probe.remove();

  const sections = figma.currentPage.children.filter((n) => n.type === 'SECTION');
  const byName = (name) => sections.find((s) => s.name === name);

  // ---------- 1. Fill the survey numbers in the persona tables ----------
  const s1 = byName('1 User Persona');
  if (s1) {
    const tables = s1.findAll((n) => n.type === 'TABLE').sort((a, b) => a.x - b.x);
    const values = [
      [
        '52.6% of the primary group (n = 19), 60.5% of all (n = 43)',
        '36.8% of the group. 76.7% of all prefer Arabic or both',
        '47.4% of the group (n = 19)',
        '63.2% of the group. 76.7% rate the calendar 4 or 5',
      ],
      [
        '73.3% of people booking for 3 or more (n = 15)',
        '66.7% of people booking for 3 or more (n = 15)',
        '33.3% had this problem. 86.7% of the group want alerts',
        '53.3% of the group rate booking as stressful (4 or 5)',
      ],
    ];
    for (let t = 0; t < Math.min(2, tables.length); t++) {
      const tb = tables[t];
      await figma.loadFontAsync(tb.cellAt(0, 0).text.fontName);
      for (let r = 0; r < 4; r++) {
        tb.cellAt(r + 1, 3).text.characters = values[t][r];
      }
    }
    log.push('persona tables filled: ' + Math.min(2, tables.length));
  } else {
    log.push('Section 1 not found');
  }

  // ---------- 2. Fix Section 5 (intro boxes and emotion circles) ----------
  const s5 = byName('5 User Journey Map');
  if (s5) {
    const info = s5.children.find((c) => c.type === 'SHAPE_WITH_TEXT' && c.text.characters.startsWith('Persona:'));
    if (info) {
      info.remove();
      const boxes = [
        ['Persona\nRawan Saad El-Din, 21, Pharmacy student', 1000],
        ['Scenario\nBooks a round trip Cairo to Jeddah for the summer holiday with her mother', 1130],
        ['Goal\nThe cheapest honest price, in Arabic, in under 10 minutes', 920],
      ];
      let x = 80;
      for (const [t, w] of boxes) {
        const s = figma.createShapeWithText();
        s.shapeType = 'ROUNDED_RECTANGLE';
        s.text.characters = t;
        s.text.fontSize = 24;
        s.resize(w, 170);
        s.fills = [{ type: 'SOLID', color: WHITE }];
        s.strokes = [{ type: 'SOLID', color: h(0xf8, 0x49, 0xc1) }];
        s.text.fills = [{ type: 'SOLID', color: DARK }];
        s5.appendChild(s);
        s.x = x;
        s.y = 180;
        x += w + 50;
      }
    }
    const ell = s5.children.filter((c) => c.type === 'SHAPE_WITH_TEXT' && c.shapeType === 'ELLIPSE');
    for (const e of ell) {
      const cx = e.x + e.width / 2;
      const cy = e.y + e.height / 2;
      e.resize(190, 190);
      e.x = cx - 95;
      e.y = cy - 95;
    }
    log.push('section 5 fixed, circles: ' + ell.length);
  }

  // ---------- 3. Build Section 6 User Flow ----------
  if (byName('6 User Flow')) {
    log.push('Section 6 already exists, skipped');
  } else if (s5) {
    const S = figma.createSection();
    S.name = '6 User Flow';
    S.fills = [{ type: 'SOLID', color: h(0xf1, 0xfe, 0xfd) }];
    S.x = 0;
    S.y = s5.y + s5.height + 240;
    S.resize(6600, 3200);

    const text = (str, x, y, size, style, w) => {
      const t = figma.createText();
      t.fontName = { family: 'Inter', style };
      t.fontSize = size;
      t.fills = [{ type: 'SOLID', color: DARK }];
      t.characters = str;
      if (w) {
        t.textAutoResize = 'HEIGHT';
        t.resize(w, t.height);
      }
      S.appendChild(t);
      t.x = x;
      t.y = y;
      return t;
    };
    text('6. User Flow', 80, 60, 72, 'Bold');
    text('Flow A: book a flight. Flow B: manage a booking. Diamonds are decisions. Green shapes are start and end points. Arrows with labels show the alternative paths and the different outcomes.', 80, 160, 26, 'Regular', 3000);

    const STYLE = {
      start: { fill: h(0xcd, 0xf4, 0xd3), stroke: h(0x66, 0xd5, 0x75), type: 'ROUNDED_RECTANGLE', w: 260, h: 110 },
      end: { fill: h(0xcd, 0xf4, 0xd3), stroke: h(0x66, 0xd5, 0x75), type: 'ROUNDED_RECTANGLE', w: 260, h: 110 },
      endbad: { fill: h(0xff, 0xcd, 0xc2), stroke: h(0xff, 0x75, 0x56), type: 'ROUNDED_RECTANGLE', w: 260, h: 110 },
      step: { fill: h(0xc2, 0xe5, 0xff), stroke: h(0x3d, 0xad, 0xff), type: 'ROUNDED_RECTANGLE', w: 260, h: 110 },
      dec: { fill: h(0xff, 0xec, 0xbd), stroke: h(0xff, 0xc9, 0x43), type: 'DIAMOND', w: 320, h: 200 },
      alt: { fill: h(0xdc, 0xcc, 0xff), stroke: h(0x87, 0x4f, 0xff), type: 'ROUNDED_RECTANGLE', w: 260, h: 110 },
    };
    const COLW = 350;
    const ROWH = 250;

    const build = async (title, originX, originY, nodes, edges) => {
      text(title, originX, originY - 90, 44, 'Bold');
      const map = {};
      for (const n of nodes) {
        const st = STYLE[n.k];
        const s = figma.createShapeWithText();
        s.shapeType = st.type;
        s.text.characters = n.t;
        s.text.fontSize = 20;
        s.resize(st.w, st.h);
        s.fills = [{ type: 'SOLID', color: st.fill }];
        s.strokes = [{ type: 'SOLID', color: st.stroke }];
        s.text.fills = [{ type: 'SOLID', color: DARK }];
        S.appendChild(s);
        s.x = originX + n.c * COLW + (320 - st.w) / 2;
        s.y = originY + n.r * ROWH + (200 - st.h) / 2;
        map[n.id] = s;
      }
      for (const e of edges) {
        const c = figma.createConnector();
        c.connectorStart = { endpointNodeId: map[e[0]].id, magnet: e[2] };
        c.connectorEnd = { endpointNodeId: map[e[1]].id, magnet: e[3] };
        c.connectorLineType = 'ELBOWED';
        c.connectorStartStrokeCap = 'NONE';
        c.connectorEndStrokeCap = 'ARROW_LINES';
        c.strokes = [{ type: 'SOLID', color: h(0x75, 0x75, 0x75) }];
        S.appendChild(c);
        if (e[4]) {
          c.text.fontName = { family: 'Inter', style: 'Medium' };
          c.text.characters = e[4];
        }
      }
    };

    // Flow A
    const A = [
      { id: 'A0', t: 'Start: user opens Tayyarti', k: 'start', c: 0, r: 2 },
      { id: 'A1', t: 'Enter route and dates', k: 'step', c: 1, r: 2 },
      { id: 'A2', t: 'Flexible dates?', k: 'dec', c: 2, r: 2 },
      { id: 'A3', t: 'Open the price calendar', k: 'alt', c: 3, r: 1 },
      { id: 'A4', t: 'Pick the cheapest day', k: 'alt', c: 4, r: 1 },
      { id: 'A5', t: 'Use the fixed dates', k: 'step', c: 3, r: 3 },
      { id: 'A6', t: 'See results with the total price', k: 'step', c: 5, r: 2 },
      { id: 'A7', t: 'Any flights found?', k: 'dec', c: 6, r: 2 },
      { id: 'A8', t: 'Suggest nearby dates or airports', k: 'alt', c: 6, r: 0 },
      { id: 'A9', t: 'Pick a flight', k: 'step', c: 7, r: 2 },
      { id: 'A10', t: 'Logged in?', k: 'dec', c: 8, r: 2 },
      { id: 'A11', t: 'Autofill saved passengers', k: 'alt', c: 9, r: 1 },
      { id: 'A12', t: 'Continue as guest with a short form', k: 'alt', c: 9, r: 3 },
      { id: 'A13', t: 'Optional extras: seat, bag, meals (nothing pre-selected)', k: 'step', c: 10, r: 2 },
      { id: 'A14', t: 'Review the total price', k: 'step', c: 11, r: 2 },
      { id: 'A15', t: 'Choose payment method and pay', k: 'step', c: 12, r: 2 },
      { id: 'A16', t: 'Payment accepted?', k: 'dec', c: 13, r: 2 },
      { id: 'A17', t: 'Booking confirmation and e-ticket', k: 'step', c: 14, r: 1 },
      { id: 'A18', t: 'Alerts for delays and gate changes', k: 'step', c: 15, r: 1 },
      { id: 'A19', t: 'End: booking complete', k: 'end', c: 16, r: 1 },
      { id: 'A20', t: 'Show the clear reason for the failure', k: 'alt', c: 14, r: 3 },
      { id: 'A21', t: 'Retry within the 15 minute seat hold?', k: 'dec', c: 15, r: 3 },
      { id: 'A22', t: 'End: hold expired, start a new search', k: 'endbad', c: 16, r: 3 },
    ];
    const AE = [
      ['A0', 'A1', 'RIGHT', 'LEFT'], ['A1', 'A2', 'RIGHT', 'LEFT'],
      ['A2', 'A3', 'TOP', 'LEFT', 'Yes'], ['A2', 'A5', 'BOTTOM', 'LEFT', 'No'],
      ['A3', 'A4', 'RIGHT', 'LEFT'], ['A4', 'A6', 'RIGHT', 'TOP'], ['A5', 'A6', 'RIGHT', 'BOTTOM'],
      ['A6', 'A7', 'RIGHT', 'LEFT'],
      ['A7', 'A8', 'TOP', 'BOTTOM', 'No'], ['A8', 'A6', 'LEFT', 'TOP'],
      ['A7', 'A9', 'RIGHT', 'LEFT', 'Yes'], ['A9', 'A10', 'RIGHT', 'LEFT'],
      ['A10', 'A11', 'TOP', 'LEFT', 'Yes'], ['A10', 'A12', 'BOTTOM', 'LEFT', 'No'],
      ['A11', 'A13', 'RIGHT', 'TOP'], ['A12', 'A13', 'RIGHT', 'BOTTOM'],
      ['A13', 'A14', 'RIGHT', 'LEFT'], ['A14', 'A15', 'RIGHT', 'LEFT'], ['A15', 'A16', 'RIGHT', 'LEFT'],
      ['A16', 'A17', 'TOP', 'LEFT', 'Yes'], ['A17', 'A18', 'RIGHT', 'LEFT'], ['A18', 'A19', 'RIGHT', 'LEFT'],
      ['A16', 'A20', 'BOTTOM', 'LEFT', 'No'], ['A20', 'A21', 'RIGHT', 'LEFT'],
      ['A21', 'A15', 'BOTTOM', 'BOTTOM', 'Yes, same or another method'],
      ['A21', 'A22', 'RIGHT', 'LEFT', 'No, hold expired'],
    ];
    await build('Flow A: Book a flight', 80, 400, A, AE);

    // Flow B
    const B = [
      { id: 'B0', t: 'Start: user opens Manage My Trip', k: 'start', c: 0, r: 1 },
      { id: 'B1', t: 'Enter booking code and last name', k: 'step', c: 1, r: 1 },
      { id: 'B2', t: 'Booking found?', k: 'dec', c: 2, r: 1 },
      { id: 'B3', t: 'Show an error and a Help link', k: 'alt', c: 2, r: 0 },
      { id: 'B4', t: 'What does the user want?', k: 'dec', c: 3, r: 1 },
      { id: 'B5', t: 'Choose a new date', k: 'step', c: 4, r: 0 },
      { id: 'B6', t: 'Show the fare difference', k: 'step', c: 5, r: 0 },
      { id: 'B7', t: 'Pay the difference', k: 'step', c: 6, r: 0 },
      { id: 'B8', t: 'End: new ticket sent', k: 'end', c: 7, r: 0 },
      { id: 'B9', t: 'Show the refund amount', k: 'step', c: 4, r: 1 },
      { id: 'B10', t: 'Confirm the cancel?', k: 'dec', c: 5, r: 1 },
      { id: 'B11', t: 'End: refund started', k: 'end', c: 6, r: 1 },
      { id: 'B11b', t: 'End: booking kept', k: 'endbad', c: 6, r: 2 },
      { id: 'B12', t: 'Check-in open (within 24 hours)?', k: 'dec', c: 4, r: 3 },
      { id: 'B13', t: 'Show the boarding pass (works offline)', k: 'step', c: 5, r: 3 },
      { id: 'B14', t: 'End: ready for the airport', k: 'end', c: 6, r: 3 },
      { id: 'B15', t: 'Show when check-in opens', k: 'alt', c: 5, r: 4 },
      { id: 'B16', t: 'End: user waits', k: 'endbad', c: 6, r: 4 },
    ];
    const BE = [
      ['B0', 'B1', 'RIGHT', 'LEFT'], ['B1', 'B2', 'RIGHT', 'LEFT'],
      ['B2', 'B3', 'TOP', 'BOTTOM', 'No'], ['B3', 'B1', 'LEFT', 'TOP'],
      ['B2', 'B4', 'RIGHT', 'LEFT', 'Yes'],
      ['B4', 'B5', 'TOP', 'LEFT', 'Change flight'], ['B5', 'B6', 'RIGHT', 'LEFT'], ['B6', 'B7', 'RIGHT', 'LEFT'], ['B7', 'B8', 'RIGHT', 'LEFT'],
      ['B4', 'B9', 'RIGHT', 'LEFT', 'Cancel'], ['B9', 'B10', 'RIGHT', 'LEFT'],
      ['B10', 'B11', 'RIGHT', 'LEFT', 'Yes'], ['B10', 'B11b', 'BOTTOM', 'LEFT', 'No'],
      ['B4', 'B12', 'BOTTOM', 'LEFT', 'Check-in'],
      ['B12', 'B13', 'RIGHT', 'LEFT', 'Yes'], ['B13', 'B14', 'RIGHT', 'LEFT'],
      ['B12', 'B15', 'BOTTOM', 'LEFT', 'No'], ['B15', 'B16', 'RIGHT', 'LEFT'],
    ];
    await build('Flow B: Manage an existing booking', 80, 400 + 5 * ROWH + 300, B, BE);

    // legend
    const ly = 400 + 5 * ROWH + 300 + 5 * ROWH + 60;
    text('How to read the flows', 80, ly, 36, 'Bold');
    const legend = [['Start or end (good outcome)', 'start'], ['Step', 'step'], ['Alternative path step', 'alt'], ['Decision', 'dec'], ['End (bad outcome)', 'endbad']];
    let lx = 80;
    for (const [t, k] of legend) {
      const st = STYLE[k];
      const s = figma.createShapeWithText();
      s.shapeType = st.type;
      s.text.characters = t;
      s.text.fontSize = 20;
      s.resize(st.w, st.h);
      s.fills = [{ type: 'SOLID', color: st.fill }];
      s.strokes = [{ type: 'SOLID', color: st.stroke }];
      s.text.fills = [{ type: 'SOLID', color: DARK }];
      S.appendChild(s);
      s.x = lx;
      s.y = ly + 80;
      lx += st.w + 70;
    }
    let maxB = 0;
    let maxR = 0;
    for (const c of S.children) {
      if (c.type === 'CONNECTOR') continue;
      maxB = Math.max(maxB, c.y + c.height);
      maxR = Math.max(maxR, c.x + c.width);
    }
    S.resize(maxR + 80, maxB + 80);
    log.push('section 6 built');
  } else {
    log.push('Section 5 not found, section 6 skipped');
  }

  figma.closePlugin('Done: ' + log.join(' | '));
})().catch((err) => {
  figma.closePlugin('Error: ' + (err && err.message ? err.message : String(err)));
});
