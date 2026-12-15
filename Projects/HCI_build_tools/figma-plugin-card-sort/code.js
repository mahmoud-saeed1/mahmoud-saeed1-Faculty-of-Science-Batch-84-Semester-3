// Fills the agreement table in Section 2 (Card Sorting).
(async () => {
  const sec = figma.currentPage.children.find((n) => n.type === 'SECTION' && n.name === '2 Card Sorting');
  if (!sec) {
    figma.closePlugin('Error: Section "2 Card Sorting" not found');
    return;
  }
  const table = sec.findOne((n) => n.type === 'TABLE');
  if (!table) {
    figma.closePlugin('Error: table not found in Section 2');
    return;
  }
  await figma.loadFontAsync(table.cellAt(0, 0).text.fontName);

  // rows follow the table order: Book, Manage, Flight Info, Explore, Account, Help, Always visible
  const rows = [
    ['4 of 5', 'Promo code (2 people put it in Explore and Offers)'],
    ['5 of 5', 'None'],
    ['3 of 5', 'Price alerts (2 put it in Book a Flight), Baggage rules (1 put it in Help and Policies)'],
    ['4 of 5', 'Hotels and cars (1 put it in Book a Flight)'],
    ['4 of 5', 'Loyalty miles (1 put it in Explore and Offers)'],
    ['5 of 5', 'None'],
    ['4 of 5', 'Language switch (1 put it in My Account)'],
  ];
  if (table.numRows < rows.length + 1) {
    figma.closePlugin('Error: table has ' + table.numRows + ' rows, expected 8');
    return;
  }
  rows.forEach((r, i) => {
    table.cellAt(i + 1, 2).text.characters = r[0];
    table.cellAt(i + 1, 3).text.characters = r[1];
  });
  table.cellAt(0, 3).text.characters = 'Cards that were moved to another group';

  // section title above the table: replace "(to fill after the sort)" wording
  const t = sec.findOne((n) => n.type === 'TEXT' && n.characters.startsWith('Check with real users'));
  if (t) {
    await figma.loadFontAsync(t.fontName);
    t.characters = 'Check with users: open card sort with 5 participants, how many put the cards in the same group';
  }
  figma.closePlugin('Done: agreement table filled (' + rows.length + ' rows)');
})().catch((err) => {
  figma.closePlugin('Error: ' + (err && err.message ? err.message : String(err)));
});
