# How to run the plugin (about 3 minutes)

You need the **Figma desktop app** (development plugins do not run in the browser).

1. Open the board in the Figma desktop app.
2. Menu: Plugins > Development > Import plugin from manifest...
3. Choose `manifest.json` in this folder.
4. Menu: Plugins > Development > "Tayyarti finish board". Wait a few seconds.
5. A message says "Done: ..." and lists what it did.

What it does:
- Writes the survey numbers in the yellow cells of the two persona tables.
- Fixes the intro boxes and the emotion circles in Section 5.
- Builds Section 6 (User Flow A and B) below Section 5.

If it says "Error: ...", send me the text of the message.

Run it once only. If Section 6 already exists it skips it.
