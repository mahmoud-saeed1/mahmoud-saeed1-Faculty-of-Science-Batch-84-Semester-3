// Polish: clears section name labels that cover the content, and fixes two wordings.
(async () => {
  const log = [];

  // 1) text fixes first (they search by section name only through content, not by name)
  const texts = figma.currentPage.findAll((n) => n.type === 'TEXT');
  const intro = texts.find((t) => t.characters.startsWith('Two personas for Tayyarti.'));
  if (intro) {
    await figma.loadFontAsync(intro.fontName);
    intro.characters =
      'Two personas for Tayyarti. Their pain points come from our Top 10 airline review (hci.pptx). The survey column in the tables shows the survey results (n = 43).';
    log.push('persona intro');
  }

  const stickies = figma.currentPage.findAll((n) => n.type === 'STICKY');
  const left = stickies.find((s) => s.text.characters.startsWith('Survey link.'));
  const right = stickies.find((s) => s.text.characters.startsWith('Fill from the real Google Form'));
  if (left) {
    await figma.loadFontAsync(left.text.fontName);
    left.text.characters = 'Survey result. Which of these problems do real users feel the most?';
  }
  if (right) {
    await figma.loadFontAsync(right.text.fontName);
    right.text.characters =
      'Survey (n = 43): extra fees 60.5%, cheapest day 53.5%, long forms 48.8%, language 41.9%. The personas use the same numbers.';
    log.push('overview sticky');
  }

  const tables = figma.currentPage.findAll((n) => n.type === 'TABLE');
  for (const tb of tables) {
    const head = tb.cellAt(0, 3);
    if (head && head.text.characters.startsWith('Survey result')) {
      await figma.loadFontAsync(head.text.fontName);
      head.text.characters = 'Survey result (n = 43)';
      log.push('table header');
    }
  }

  // 2) clear all section names so the grey labels stop covering titles and shapes
  const sections = figma.currentPage.findAll((n) => n.type === 'SECTION');
  for (const s of sections) s.name = '';
  log.push('sections cleared: ' + sections.length);

  figma.closePlugin('Done: ' + log.join(' | '));
})().catch((err) => {
  figma.closePlugin('Error: ' + (err && err.message ? err.message : String(err)));
});
