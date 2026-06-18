from pathlib import Path

from reportlab.lib import colors
from reportlab.lib.pagesizes import letter
from reportlab.lib.styles import ParagraphStyle, getSampleStyleSheet
from reportlab.lib.units import inch
from reportlab.platypus import (
    PageBreak,
    Paragraph,
    Preformatted,
    SimpleDocTemplate,
    Spacer,
)


ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "docs" / "investigacion-pruebas-unitarias.md"
OUTPUT = ROOT / "output" / "pdf" / "investigacion-pruebas-unitarias.pdf"


def clean_inline(text: str) -> str:
    replacements = {
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        "`": "",
        "**": "",
    }
    for original, replacement in replacements.items():
        text = text.replace(original, replacement)
    return text


def add_footer(canvas, doc):
    canvas.saveState()
    canvas.setFont("Helvetica", 8)
    canvas.setFillColor(colors.HexColor("#555555"))
    canvas.drawString(inch, 0.45 * inch, "Investigacion: Pruebas unitarias en Spring Boot utilizando Mockito")
    canvas.drawRightString(7.5 * inch, 0.45 * inch, f"Pagina {doc.page}")
    canvas.restoreState()


def build_story():
    styles = getSampleStyleSheet()
    styles.add(
        ParagraphStyle(
            name="DocTitle",
            parent=styles["Title"],
            fontName="Helvetica-Bold",
            fontSize=18,
            leading=22,
            textColor=colors.HexColor("#16324f"),
            spaceAfter=14,
        )
    )
    styles.add(
        ParagraphStyle(
            name="Section",
            parent=styles["Heading2"],
            fontName="Helvetica-Bold",
            fontSize=13,
            leading=16,
            textColor=colors.HexColor("#0f4c5c"),
            spaceBefore=12,
            spaceAfter=7,
        )
    )
    styles.add(
        ParagraphStyle(
            name="Body",
            parent=styles["BodyText"],
            fontName="Helvetica",
            fontSize=9.5,
            leading=13,
            spaceAfter=6,
        )
    )
    styles.add(
        ParagraphStyle(
            name="BulletBody",
            parent=styles["Body"],
            leftIndent=16,
            firstLineIndent=-8,
        )
    )
    code_style = ParagraphStyle(
        name="Code",
        fontName="Courier",
        fontSize=7.4,
        leading=9,
        textColor=colors.HexColor("#202124"),
        backColor=colors.HexColor("#f3f5f7"),
        borderColor=colors.HexColor("#d9dee3"),
        borderWidth=0.4,
        borderPadding=5,
        spaceBefore=4,
        spaceAfter=8,
    )

    story = []
    in_code = False
    code_lines = []

    def flush_code():
        if code_lines:
            story.append(Preformatted("\n".join(code_lines), code_style, maxLineLength=95))
            code_lines.clear()

    for raw_line in SOURCE.read_text(encoding="utf-8").splitlines():
        line = raw_line.rstrip()
        if line.startswith("```"):
            if in_code:
                flush_code()
                in_code = False
            else:
                in_code = True
            continue

        if in_code:
            code_lines.append(line)
            continue

        if not line:
            story.append(Spacer(1, 4))
            continue

        if line.startswith("# "):
            story.append(Paragraph(clean_inline(line[2:]), styles["DocTitle"]))
            continue

        if line.startswith("## "):
            story.append(Paragraph(clean_inline(line[3:]), styles["Section"]))
            continue

        if line.startswith("### "):
            story.append(Paragraph(clean_inline(line[4:]), styles["Heading3"]))
            continue

        if line.startswith("|"):
            story.append(Preformatted(line, code_style, maxLineLength=95))
            continue

        if line.startswith("- "):
            story.append(Paragraph(f"- {clean_inline(line[2:])}", styles["BulletBody"]))
            continue

        numbered = line.split(". ", 1)
        if len(numbered) == 2 and numbered[0].isdigit():
            story.append(Paragraph(f"{numbered[0]}. {clean_inline(numbered[1])}", styles["BulletBody"]))
            continue

        story.append(Paragraph(clean_inline(line), styles["Body"]))

        if line == "## Desarrollo practico aplicado":
            story.append(PageBreak())

    flush_code()
    return story


def main():
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    doc = SimpleDocTemplate(
        str(OUTPUT),
        pagesize=letter,
        rightMargin=0.75 * inch,
        leftMargin=0.75 * inch,
        topMargin=0.75 * inch,
        bottomMargin=0.75 * inch,
        title="Investigacion: Pruebas unitarias en Spring Boot utilizando Mockito",
    )
    doc.build(build_story(), onFirstPage=add_footer, onLaterPages=add_footer)
    print(OUTPUT)


if __name__ == "__main__":
    main()
