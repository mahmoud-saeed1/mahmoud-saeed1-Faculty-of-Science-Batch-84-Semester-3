# -*- coding: utf-8 -*-
"""
Automated Markdown to PDF Conversion Engine
Enforces:
- Strict RTL for Arabic text, headings, lists, tables, and blockquotes.
- Strict LTR for all code blocks, inline code, and syntax snippets.
- High-fidelity printing layout via Headless Chrome / Edge.
- Master all-in-one merged book generation via pypdf.
"""

import os
import glob
import re
import subprocess
import tempfile
import markdown
from pypdf import PdfWriter

# Directories
BASE_DIR = r"E:\GoGo\Projects"
INPUT_DIR = os.path.join(BASE_DIR, "All_Projects_Docs_MD")
OUTPUT_DIR = os.path.join(BASE_DIR, "All_Projects_Docs_PDF")

# Find Browser (Chrome or Edge)
def get_browser_exe():
    candidates = [
        r"C:\Program Files\Google\Chrome\Application\chrome.exe",
        r"C:\Program Files (x86)\Google\Chrome\Application\chrome.exe",
        r"C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe",
        r"C:\Program Files\Microsoft\Edge\Application\msedge.exe"
    ]
    for c in candidates:
        if os.path.exists(c):
            return c
    return None

BROWSER_EXE = get_browser_exe()
if not BROWSER_EXE:
    raise RuntimeError("No suitable headless browser (Chrome/Edge) found on system!")

print(f"Using Browser for PDF Rendering: {BROWSER_EXE}")

HTML_TEMPLATE = """<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <title>{title}</title>
    <style>
        @page {{
            size: A4;
            margin: 18mm 14mm 18mm 14mm;
        }}
        
        * {{
            box-sizing: border-box;
        }}

        body {{
            font-family: 'Segoe UI', Tahoma, Arial, sans-serif;
            direction: rtl;
            text-align: right;
            line-height: 1.8;
            font-size: 13.5px;
            color: #1e293b;
            background-color: #ffffff;
            margin: 0;
            padding: 0;
        }}

        /* Document Header Banner */
        .doc-header {{
            border-bottom: 2px solid #2563eb;
            padding-bottom: 12px;
            margin-bottom: 25px;
        }}

        .doc-category {{
            font-size: 12px;
            font-weight: bold;
            color: #2563eb;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }}

        /* Headings */
        h1 {{
            font-size: 24px;
            color: #0f172a;
            margin-top: 10px;
            margin-bottom: 15px;
            border-bottom: 1px solid #e2e8f0;
            padding-bottom: 8px;
            page-break-after: avoid;
        }}

        h2 {{
            font-size: 18px;
            color: #1e3a8a;
            margin-top: 25px;
            margin-bottom: 12px;
            border-right: 4px solid #2563eb;
            padding-right: 10px;
            page-break-after: avoid;
        }}

        h3 {{
            font-size: 15px;
            color: #0f172a;
            margin-top: 20px;
            margin-bottom: 10px;
            page-break-after: avoid;
        }}

        p {{
            margin-top: 0;
            margin-bottom: 12px;
            text-align: justify;
        }}

        /* Lists */
        ul, ol {{
            padding-right: 25px;
            padding-left: 0;
            margin-bottom: 15px;
        }}

        li {{
            margin-bottom: 6px;
        }}

        /* Tables (Strict RTL alignment for text, clean borders) */
        table {{
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
            font-size: 12.5px;
            page-break-inside: avoid;
        }}

        th, td {{
            border: 1px solid #cbd5e1;
            padding: 9px 12px;
            text-align: right;
        }}

        th {{
            background-color: #1e293b;
            color: #ffffff;
            font-weight: 600;
        }}

        tr:nth-child(even) {{
            background-color: #f8fafc;
        }}

        /* Blockquotes / Callout Alerts */
        blockquote {{
            border-right: 4px solid #3b82f6;
            background-color: #eff6ff;
            color: #1e40af;
            padding: 12px 16px;
            margin: 18px 0;
            border-radius: 4px 0 0 4px;
            page-break-inside: avoid;
        }}

        /* ==================================================================
           STRICT LTR ISOLATION FOR CODE BLOCKS AND SNIPPETS
           ================================================================== */
        pre {{
            direction: ltr !important;
            text-align: left !important;
            unicode-bidi: embed !important;
            background-color: #0f172a !important;
            color: #f8fafc !important;
            padding: 14px 18px !important;
            border-radius: 6px !important;
            font-family: 'Consolas', 'Courier New', monospace !important;
            font-size: 12px !important;
            line-height: 1.5 !important;
            overflow-x: auto !important;
            margin: 16px 0 !important;
            border: 1px solid #334155 !important;
            page-break-inside: avoid !important;
        }}

        code {{
            direction: ltr !important;
            unicode-bidi: embed !important;
            font-family: 'Consolas', 'Courier New', monospace !important;
            background-color: #e2e8f0;
            color: #0f172a;
            padding: 2px 6px;
            border-radius: 4px;
            font-size: 11.5px;
        }}

        pre code {{
            background-color: transparent !important;
            color: inherit !important;
            padding: 0 !important;
            font-size: 12px !important;
            display: block;
        }}

        /* Horizontal Rule */
        hr {{
            border: 0;
            border-top: 1px solid #cbd5e1;
            margin: 25px 0;
        }}

        /* Footer */
        .doc-footer {{
            margin-top: 40px;
            border-top: 1px solid #e2e8f0;
            padding-top: 10px;
            text-align: center;
            font-size: 11px;
            color: #94a3b8;
        }}
    </style>
</head>
<body>
    <div class="doc-header">
        <div class="doc-category">{category}</div>
    </div>
    
    <div class="content">
        {content}
    </div>

    <div class="doc-footer">
        TechZone & Clinic Academic Term Projects Documentation • Generated for Batch 84 Science
    </div>
</body>
</html>
"""

def convert_md_to_pdf(md_path, pdf_path, category_name):
    with open(md_path, "r", encoding="utf-8") as f:
        md_text = f.read()

    # Extract title from first heading if available
    title_match = re.search(r"^#\s+(.+)$", md_text, re.MULTILINE)
    title = title_match.group(1).strip() if title_match else os.path.basename(md_path)

    # Convert markdown to HTML with tables, code fences, etc.
    html_content = markdown.markdown(
        md_text,
        extensions=["extra", "tables", "fenced_code", "nl2br", "sane_lists"]
    )

    full_html = HTML_TEMPLATE.format(
        title=title,
        category=category_name,
        content=html_content
    )

    # Save to temp HTML file
    temp_html_fd, temp_html_path = tempfile.mkstemp(suffix=".html", prefix="report_", text=True)
    with os.fdopen(temp_html_fd, "w", encoding="utf-8") as tf:
        tf.write(full_html)

    # Output directory
    os.makedirs(os.path.dirname(pdf_path), exist_ok=True)

    # Run Chrome / Edge headless
    cmd = [
        BROWSER_EXE,
        "--headless=new",
        "--disable-gpu",
        "--no-pdf-header-footer",
        f"--print-to-pdf={pdf_path}",
        f"file:///{temp_html_path.replace(os.sep, '/')}"
    ]

    res = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    
    # Clean up temp html
    try:
        os.remove(temp_html_path)
    except Exception:
        pass

    if os.path.exists(pdf_path) and os.path.getsize(pdf_path) > 0:
        print(f"✔ Generated PDF ({os.path.getsize(pdf_path):,} bytes): {os.path.basename(pdf_path)}")
        return True
    else:
        print(f"❌ Failed to generate PDF for: {md_path}")
        return False

def main():
    print(f"Starting batch PDF conversion from:\n  {INPUT_DIR}\nto:\n  {OUTPUT_DIR}\n")
    
    os.makedirs(OUTPUT_DIR, exist_ok=True)
    
    # 1. Collect all MD files
    md_files = sorted(glob.glob(os.path.join(INPUT_DIR, "**", "*.md"), recursive=True))
    print(f"Found {len(md_files)} Markdown files to convert.\n")

    generated_pdfs = []

    for md_file in md_files:
        rel_path = os.path.relpath(md_file, INPUT_DIR)
        sub_dir = os.path.dirname(rel_path)
        base_name = os.path.splitext(os.path.basename(md_file))[0]
        pdf_rel_path = os.path.join(sub_dir, base_name + ".pdf")
        pdf_full_path = os.path.join(OUTPUT_DIR, pdf_rel_path)

        # Category Name
        if "01-OOP" in rel_path:
            category = "CS206: Java OOP Project Documentation"
        elif "02-Web" in rel_path:
            category = "Web Development Project Documentation"
        else:
            category = "Academic Projects Master Overview"

        if convert_md_to_pdf(md_file, pdf_full_path, category):
            generated_pdfs.append(pdf_full_path)

    # 2. Merge all PDFs into Master All-In-One Book
    if generated_pdfs:
        print(f"\nMerging {len(generated_pdfs)} PDFs into Master All-In-One Guide...")
        master_pdf_path = os.path.join(OUTPUT_DIR, "00-ALL-IN-ONE-PROJECTS-MASTER-BOOK.pdf")
        
        merger = PdfWriter()
        
        # Sort so that Master Index is first, then OOP in order, then Web in order
        def sort_key(p):
            name = os.path.basename(p)
            if "MASTER-INDEX" in name:
                return "00"
            if "01-OOP" in p:
                return "01_" + name
            if "02-Web" in p:
                return "02_" + name
            return "99_" + name

        ordered_pdfs = sorted(generated_pdfs, key=sort_key)

        for pdf in ordered_pdfs:
            try:
                merger.append(pdf)
            except Exception as e:
                print(f"Warning merging {os.path.basename(pdf)}: {e}")

        with open(master_pdf_path, "wb") as mf:
            merger.write(mf)

        print(f"\n🎉 MASTER BOOK GENERATED SUCCESSFULLY:")
        print(f"   {master_pdf_path} ({os.path.getsize(master_pdf_path):,} bytes)")

if __name__ == "__main__":
    main()
