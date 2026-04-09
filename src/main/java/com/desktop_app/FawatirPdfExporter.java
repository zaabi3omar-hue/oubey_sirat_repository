package com.desktop_app;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import javax.imageio.ImageIO;

public final class FawatirPdfExporter {
    private static final float DESIGN_WIDTH = 500f;
    private static final float DESIGN_HEIGHT = 792f;
    private static final float PAGE_PADDING = 12f;
    private static final float GRID_STEP = 24f;
    private static final float KAPPA = 0.55228475f;

    private FawatirPdfExporter() {
    }

    public static void export(Fawatir facture, File targetFile) throws IOException {
        if (facture == null) {
            throw new IllegalArgumentException("facture cannot be null");
        }
        if (targetFile == null) {
            throw new IllegalArgumentException("targetFile cannot be null");
        }

        Path targetPath = targetFile.toPath().toAbsolutePath().normalize();
        Path parent = targetPath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            FontBundle fonts = loadFonts(document);
            PDImageXObject logo = loadLogo(document);
            Canvas canvas = new Canvas(page);

            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                drawBackground(content, canvas);
                drawHeader(content, canvas, fonts, logo, facture);
                float bodyBottom = drawTable(content, canvas, fonts, facture);
                drawSummaries(content, canvas, fonts, facture, bodyBottom);
                drawFooter(content, canvas, fonts, facture, bodyBottom);
            }

            document.save(targetPath.toFile());
        }

        if (!Files.exists(targetPath) || Files.size(targetPath) == 0) {
            throw new IOException("PDF file was not created correctly: " + targetPath);
        }
    }

    private static void drawBackground(PDPageContentStream content, Canvas canvas) throws IOException {
        fillRect(content, canvas, 0, 0, DESIGN_WIDTH, DESIGN_HEIGHT, 255, 255, 255);
    }

    private static void drawHeader(
            PDPageContentStream content,
            Canvas canvas,
            FontBundle fonts,
            PDImageXObject logo,
            Fawatir facture) throws IOException {
        fillRect(content, canvas, 25, 42, 152, 110, 255, 255, 255);

        String[] officeLines = {
                "Bureau d'etude topographie",
                "Mohamed El Ghali",
                "Geometre topographe",
                "34 avenue Habib Bourguiba",
                "3 eme etage B.13 2080 Ariana",
                "MF: 1258871/A"
        };
        float textY = 55f;
        for (String line : officeLines) {
            drawCenteredText(content, fonts.boldItalic, 12f, canvas, 35f, textY, 132f, line);
            textY += 15f;
        }

        if (logo != null) {
            content.drawImage(logo, canvas.left(250), canvas.bottom(25, 110), canvas.width(145), canvas.height(110));
        }

        drawText(content, fonts.regular, 14f, canvas.left(30), canvas.top(190), "Tunis le:");

        fillRoundedRect(content, canvas, 30, 213, 175, 28, 4, 255, 255, 255);
        strokeRoundedRect(content, canvas, 30, 213, 175, 28, 4, 0, 0, 0, 1f);
        drawText(content, fonts.bold, 14f, canvas.left(42), canvas.top(231), safeValue(facture.getDate()));

        fillRoundedRect(content, canvas, 30, 260, 200, 32, 4, 255, 255, 255);
        strokeRoundedRect(content, canvas, 30, 260, 200, 32, 4, 0, 0, 0, 1f);
        drawCenteredText(content, fonts.bold, 18f, canvas, 30f, 281f, 200f, "FACTURE N°: " + safeValue(facture.getFacture()));

        fillRoundedRect(content, canvas, 245, 188, 228, 76, 28, 255, 255, 255);
        strokeRoundedRect(content, canvas, 245, 188, 228, 76, 28, 195, 195, 195, 6f);

        drawText(content, fonts.bold, 14f, canvas.left(262), canvas.top(216), "client :");
        drawRightAlignedText(content, fonts.bold, 14f, canvas.left(457), canvas.top(216), safeValue(facture.getNomduclient()));
        drawText(content, fonts.bold, 14f, canvas.left(262), canvas.top(240), "MF :");
        drawRightAlignedText(content, fonts.bold, 14f, canvas.left(457), canvas.top(240), safeValue(facture.getMatricule()));
    }

    private static float drawTable(
            PDPageContentStream content,
            Canvas canvas,
            FontBundle fonts,
            Fawatir facture) throws IOException {
        float tableX = 15f;
        float tableY = 388f;
        float[] widths = {58f, 246f, 50f, 58f, 58f};
        float headerHeight = 32f;
        float minBodyHeight = 133f;

        List<Designation> designations = facture.getDesignations().isEmpty()
                ? List.of(new Designation("-", 1, 0))
                : facture.getDesignations();

        float bodyHeight = Math.max(minBodyHeight, 18f + (designations.size() * 16f));
        float totalWidth = 0;
        for (float width : widths) {
            totalWidth += width;
        }

        float currentX = tableX;
        String[] headers = {"Qté", "Désignation", "T.TVA", "P.U.H.T", "P.T.H.T"};
        int[][] headerColors = {
                {255, 255, 255},
                {255, 255, 255},
                {255, 255, 255},
                {255, 255, 255},
                {255, 255, 255}
        };

        for (int i = 0; i < widths.length; i++) {
            fillRect(content, canvas, currentX, tableY, widths[i], headerHeight, headerColors[i][0], headerColors[i][1], headerColors[i][2]);
            strokeRect(content, canvas, currentX, tableY, widths[i], headerHeight, 0, 0, 0, 1f);
            drawCenteredText(content, fonts.bold, 12f, canvas, currentX, tableY + 21f, widths[i], headers[i]);
            currentX += widths[i];
        }

        currentX = tableX;
        for (int i = 0; i < widths.length; i++) {
            fillRect(content, canvas, currentX, tableY + headerHeight, widths[i], bodyHeight, 255, 255, 255);
            strokeRect(content, canvas, currentX, tableY + headerHeight, widths[i], bodyHeight, 0, 0, 0, 1f);
            currentX += widths[i];
        }

        float lineY = tableY + headerHeight + 20f;
        for (Designation designation : designations) {
            drawCenteredText(content, fonts.regular, 13f, canvas, tableX, lineY, widths[0], formatNumber(designation.getQte()));
            drawText(content, fonts.regular, 13f, canvas.left(tableX + widths[0] + 6f), canvas.top(lineY), safeValue(designation.getDesignation()));
            drawCenteredText(content, fonts.regular, 13f, canvas, tableX + widths[0] + widths[1], lineY, widths[2], formatPercent(facture.getTvaRate()));
            drawRightAlignedText(content, fonts.regular, 13f, canvas.left(tableX + widths[0] + widths[1] + widths[2] + widths[3] - 6f), canvas.top(lineY), formatMoney(designation.getPuht()));
            drawRightAlignedText(content, fonts.regular, 13f, canvas.left(tableX + totalWidth - 6f), canvas.top(lineY), formatMoney(designation.getPtht()));
            lineY += 16f;
        }

        return tableY + headerHeight + bodyHeight;
    }

    private static void drawSummaries(
            PDPageContentStream content,
            Canvas canvas,
            FontBundle fonts,
            Fawatir facture,
            float bodyBottom) throws IOException {
        float blockY = bodyBottom + 7f;

        drawTwoColumnSummary(
                content,
                canvas,
                fonts,
                25f,
                blockY,
                120f,
                90f,
                new float[] {22f, 22f, 24f},
                new String[] {"Taux TVA", "Assiette", "Montant TVA"},
                new String[] {formatPercent(facture.getTvaRate()), formatMoney(facture.getAssiette()), formatMoney(facture.getMontantTva())},
                new int[][] {{255, 255, 255}, {255, 255, 255}, {255, 255, 255}});

        drawTwoColumnSummary(
                content,
                canvas,
                fonts,
                249f,
                blockY,
                136f,
                90f,
                new float[] {22f, 22f, 24f},
                new String[] {"Total H.T", "Total TVA", "Totat TTC"},
                new String[] {formatMoney(facture.getAssiette()), formatMoney(facture.getMontantTva()), formatMoney(facture.getTotalTtc())},
                new int[][] {{255, 255, 255}, {255, 255, 255}, {255, 255, 255}});

        drawTwoColumnSummary(
                content,
                canvas,
                fonts,
                249f,
                blockY + 76f,
                146f,
                80f,
                new float[] {21f, 21f},
                new String[] {"Droit De Timbre", "Net à Payer"},
                new String[] {formatMoney(facture.getTimbre()), formatMoney(facture.getNetAPayer())},
                new int[][] {{255, 255, 255}, {255, 255, 255}});
    }

    private static void drawFooter(
            PDPageContentStream content,
            Canvas canvas,
            FontBundle fonts,
            Fawatir facture,
            float bodyBottom) throws IOException {
        float blockY = bodyBottom + 7f;
        float amountY = blockY + 127f;

        drawText(content, fonts.bold, 10.5f, canvas.left(25), canvas.top(amountY), "Arreter la presente facture a la somme de:");
        drawText(content, fonts.regular, 10.5f, canvas.left(265), canvas.top(amountY), formatAmountInWords(facture.getNetAPayer()));

        float signatureY = amountY + 34f;
        drawCenteredText(content, fonts.bold, 11f, canvas, 25f, signatureY, 195f, "Signature client");
        drawCenteredText(content, fonts.bold, 11f, canvas, 280f, signatureY, 195f, "Cachet & signature");

        strokeRect(content, canvas, 25, signatureY + 17f, 195, 48, 45, 45, 45, 1f);
        strokeRect(content, canvas, 280, signatureY + 17f, 195, 48, 45, 45, 45, 1f);
    }

    private static void drawTwoColumnSummary(
            PDPageContentStream content,
            Canvas canvas,
            FontBundle fonts,
            float x,
            float y,
            float labelWidth,
            float valueWidth,
            float[] rowHeights,
            String[] labels,
            String[] values,
            int[][] labelColors) throws IOException {
        float currentY = y;
        for (int i = 0; i < rowHeights.length; i++) {
            fillRect(content, canvas, x, currentY, labelWidth, rowHeights[i], labelColors[i][0], labelColors[i][1], labelColors[i][2]);
            fillRect(content, canvas, x + labelWidth, currentY, valueWidth, rowHeights[i], 255, 255, 255);
            strokeRect(content, canvas, x, currentY, labelWidth, rowHeights[i], 0, 0, 0, 1f);
            strokeRect(content, canvas, x + labelWidth, currentY, valueWidth, rowHeights[i], 0, 0, 0, 1f);

            float baseline = currentY + (rowHeights[i] * 0.72f);
            drawText(content, fonts.bold, 11f, canvas.left(x + 6f), canvas.top(baseline), labels[i]);
            drawRightAlignedText(content, fonts.bold, 11f, canvas.left(x + labelWidth + valueWidth - 6f), canvas.top(baseline), values[i]);
            currentY += rowHeights[i];
        }
    }

    private static void fillRect(
            PDPageContentStream content,
            Canvas canvas,
            float x,
            float y,
            float width,
            float height,
            int r,
            int g,
            int b) throws IOException {
        content.setNonStrokingColor(r, g, b);
        content.addRect(canvas.left(x), canvas.bottom(y, height), canvas.width(width), canvas.height(height));
        content.fill();
        content.setNonStrokingColor(0, 0, 0);
    }

    private static void strokeRect(
            PDPageContentStream content,
            Canvas canvas,
            float x,
            float y,
            float width,
            float height,
            int r,
            int g,
            int b,
            float lineWidth) throws IOException {
        content.setLineWidth(lineWidth);
        content.setStrokingColor(r, g, b);
        content.addRect(canvas.left(x), canvas.bottom(y, height), canvas.width(width), canvas.height(height));
        content.stroke();
    }

    private static void fillRoundedRect(
            PDPageContentStream content,
            Canvas canvas,
            float x,
            float y,
            float width,
            float height,
            float radius,
            int r,
            int g,
            int b) throws IOException {
        content.setNonStrokingColor(r, g, b);
        appendRoundedRect(content, canvas.left(x), canvas.bottom(y, height), canvas.width(width), canvas.height(height), canvas.scale(radius));
        content.fill();
        content.setNonStrokingColor(0, 0, 0);
    }

    private static void strokeRoundedRect(
            PDPageContentStream content,
            Canvas canvas,
            float x,
            float y,
            float width,
            float height,
            float radius,
            int r,
            int g,
            int b,
            float lineWidth) throws IOException {
        content.setLineWidth(lineWidth);
        content.setStrokingColor(r, g, b);
        appendRoundedRect(content, canvas.left(x), canvas.bottom(y, height), canvas.width(width), canvas.height(height), canvas.scale(radius));
        content.stroke();
    }

    private static void appendRoundedRect(
            PDPageContentStream content,
            float x,
            float y,
            float width,
            float height,
            float radius) throws IOException {
        float c = radius * KAPPA;
        content.moveTo(x + radius, y);
        content.lineTo(x + width - radius, y);
        content.curveTo(x + width - radius + c, y, x + width, y + radius - c, x + width, y + radius);
        content.lineTo(x + width, y + height - radius);
        content.curveTo(x + width, y + height - radius + c, x + width - radius + c, y + height, x + width - radius, y + height);
        content.lineTo(x + radius, y + height);
        content.curveTo(x + radius - c, y + height, x, y + height - radius + c, x, y + height - radius);
        content.lineTo(x, y + radius);
        content.curveTo(x, y + radius - c, x + radius - c, y, x + radius, y);
        content.closePath();
    }

    private static void drawLine(PDPageContentStream content, float x1, float y1, float x2, float y2) throws IOException {
        content.moveTo(x1, y1);
        content.lineTo(x2, y2);
        content.stroke();
    }

    private static void drawText(PDPageContentStream content, PDFont font, float fontSize, float x, float y, String text)
            throws IOException {
        content.beginText();
        content.setFont(font, fontSize);
        content.newLineAtOffset(x, y);
        content.showText(safeValue(text));
        content.endText();
    }

    private static void drawCenteredText(
            PDPageContentStream content,
            PDFont font,
            float fontSize,
            Canvas canvas,
            float x,
            float y,
            float width,
            String text) throws IOException {
        String value = safeValue(text);
        float left = canvas.left(x);
        float textWidth = width(font, fontSize, value);
        float drawX = left + Math.max(0, (canvas.width(width) - textWidth) / 2f);
        drawText(content, font, fontSize, drawX, canvas.top(y), value);
    }

    private static void drawRightAlignedText(
            PDPageContentStream content,
            PDFont font,
            float fontSize,
            float rightX,
            float y,
            String text) throws IOException {
        String value = safeValue(text);
        drawText(content, font, fontSize, rightX - width(font, fontSize, value), y, value);
    }

    private static float width(PDFont font, float fontSize, String text) throws IOException {
        return font.getStringWidth(safeValue(text)) / 1000f * fontSize;
    }

    private static PDImageXObject loadLogo(PDDocument document) throws IOException {
        try (InputStream inputStream = FawatirPdfExporter.class.getResourceAsStream("/com/desktop_app/icon.jpeg")) {
            if (inputStream == null) {
                return null;
            }
            BufferedImage image = ImageIO.read(inputStream);
            if (image == null) {
                return null;
            }
            return LosslessFactory.createFromImage(document, image);
        }
    }

    private static FontBundle loadFonts(PDDocument document) throws IOException {
        PDFont regular = loadFont(document, new String[] {
                "C:/Windows/Fonts/arial.ttf",
                "C:/Windows/Fonts/calibri.ttf"
        }, PDType1Font.HELVETICA);
        PDFont bold = loadFont(document, new String[] {
                "C:/Windows/Fonts/arialbd.ttf",
                "C:/Windows/Fonts/calibrib.ttf"
        }, PDType1Font.HELVETICA_BOLD);
        PDFont boldItalic = loadFont(document, new String[] {
                "C:/Windows/Fonts/arialbi.ttf",
                "C:/Windows/Fonts/calibriz.ttf",
                "C:/Windows/Fonts/arialbd.ttf"
        }, PDType1Font.HELVETICA_BOLD);
        return new FontBundle(regular, bold, boldItalic);
    }

    private static PDFont loadFont(PDDocument document, String[] candidates, PDFont fallback) throws IOException {
        for (String candidate : candidates) {
            File file = new File(candidate);
            if (file.isFile()) {
                return PDType0Font.load(document, file);
            }
        }
        return fallback;
    }

    private static String safeValue(String value) {
        return value == null ? "" : value.trim();
    }

    private static String formatMoney(double value) {
        return String.format(Locale.US, "%.3f", round3(value));
    }

    private static String formatNumber(double value) {
        double rounded = round3(value);
        if (Math.abs(rounded - Math.rint(rounded)) < 0.0001) {
            return String.valueOf((int) Math.rint(rounded));
        }
        return formatMoney(rounded);
    }

    private static String formatPercent(double value) {
        return formatNumber(value) + "%";
    }

    private static double round3(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }

    private static String formatAmountInWords(double amount) {
        double rounded = round3(amount);
        int dinars = (int) Math.floor(rounded);
        int millimes = (int) Math.round((rounded - dinars) * 1000.0);

        if (millimes == 1000) {
            dinars += 1;
            millimes = 0;
        }

        String dinarsWords = dinars == 0 ? "Zero" : convertIntegerPart(dinars);
        return dinarsWords + " Dinars et " + millimes + " Millimes";
    }

    private static String convertIntegerPart(int value) {
        if (value == 0) {
            return "zero";
        }

        String[] scaleNames = {"", "mille", "million", "milliard"};
        int scaleIndex = 0;
        List<String> parts = new ArrayList<>();

        while (value > 0) {
            int chunk = value % 1000;
            if (chunk != 0) {
                String chunkWords = convertUnderThousand(chunk);
                String scale = scaleNames[Math.min(scaleIndex, scaleNames.length - 1)];

                if (scaleIndex == 1) {
                    if (chunk == 1) {
                        parts.add("mille");
                    } else {
                        parts.add(chunkWords + " mille");
                    }
                } else if (scaleIndex >= 2) {
                    if (chunk > 1) {
                        parts.add(chunkWords + " " + scale + "s");
                    } else {
                        parts.add(chunkWords + " " + scale);
                    }
                } else {
                    parts.add(chunkWords);
                }
            }
            value /= 1000;
            scaleIndex++;
        }

        StringBuilder builder = new StringBuilder();
        for (int i = parts.size() - 1; i >= 0; i--) {
            if (builder.length() > 0) {
                builder.append(" ");
            }
            builder.append(parts.get(i));
        }
        return builder.toString().trim();
    }

    private static String convertUnderThousand(int value) {
        if (value < 100) {
            return convertUnderHundred(value);
        }

        int hundreds = value / 100;
        int remainder = value % 100;
        StringBuilder builder = new StringBuilder();

        if (hundreds == 1) {
            builder.append("cent");
        } else {
            builder.append(convertUnderHundred(hundreds)).append(" cent");
        }

        if (hundreds > 1 && remainder == 0) {
            builder.append("s");
        }

        if (remainder > 0) {
            builder.append(" ").append(convertUnderHundred(remainder));
        }

        return builder.toString().trim();
    }

    private static String convertUnderHundred(int value) {
        String[] units = {
                "zero", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf",
                "dix", "onze", "douze", "treize", "quatorze", "quinze", "seize"
        };
        String[] tens = {
                "", "", "vingt", "trente", "quarante", "cinquante", "soixante"
        };

        if (value < 17) {
            return units[value];
        }
        if (value < 20) {
            return "dix-" + units[value - 10];
        }
        if (value < 70) {
            int ten = value / 10;
            int unit = value % 10;
            String tenWord = tens[ten];
            if (unit == 0) return tenWord;
            if (unit == 1) return tenWord + " et un";
            return tenWord + "-" + units[unit];
        }
        if (value < 80) {
            if (value == 71) return "soixante et onze";
            return "soixante-" + convertUnderHundred(value - 60);
        }
        if (value == 80) {
            return "quatre-vingts";
        }
        if (value < 100) {
            return "quatre-vingt-" + convertUnderHundred(value - 80);
        }
        return "";
    }

    private static final class FontBundle {
        private final PDFont regular;
        private final PDFont bold;
        private final PDFont boldItalic;

        private FontBundle(PDFont regular, PDFont bold, PDFont boldItalic) {
            this.regular = regular;
            this.bold = bold;
            this.boldItalic = boldItalic;
        }
    }

    private static final class Canvas {
        private final float pageHeight;
        private final float scale;
        private final float offsetX;
        private final float offsetY;

        private Canvas(PDPage page) {
            float pageWidth = page.getMediaBox().getWidth();
            this.pageHeight = page.getMediaBox().getHeight();
            this.scale = Math.min((pageWidth - (PAGE_PADDING * 2f)) / DESIGN_WIDTH,
                    (pageHeight - (PAGE_PADDING * 2f)) / DESIGN_HEIGHT);
            this.offsetX = (pageWidth - (DESIGN_WIDTH * scale)) / 2f;
            this.offsetY = PAGE_PADDING;
        }

        private float left(float value) {
            return offsetX + (value * scale);
        }

        private float top(float value) {
            return pageHeight - offsetY - (value * scale);
        }

        private float bottom(float topValue, float height) {
            return pageHeight - offsetY - ((topValue + height) * scale);
        }

        private float width(float value) {
            return value * scale;
        }

        private float height(float value) {
            return value * scale;
        }

        private float scale(float value) {
            return value * scale;
        }
    }
}
