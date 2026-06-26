package org.ethelred.scratch.font;

import net.java.dev.typecast.exchange.SVGExporter;
import net.java.dev.typecast.ot.TTFont;
import net.java.dev.typecast.ot.table.TableException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;
import picocli.CommandLine;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class App implements Runnable {

    private SVGExporter svgExporter;

    public static void main(String... args) {
        System.exit(
                new CommandLine(new App()).execute(args)
        );
    }

    @CommandLine.Option(names = "--font", description = "Path to font file.", required = true)
    Path fontPath;

    @Override
    public void run() {
        try {
            var data = Files.readAllBytes(fontPath);
            var font = new TTFont(data, 0);
            svgExporter = new SVGExporter(font, 'a', 'a', "abc", false, false);
            var svgData = svgRender();

        } catch (IOException | TableException | ParserConfigurationException | SAXException | TransformerException e) {
            throw new RuntimeException(e);
        }
    }

    private byte[] svgRender() throws IOException, TransformerException, SAXException, ParserConfigurationException, TableException {
        byte[] bytes;
        try (var os = new ByteArrayOutputStream(); var ps = new PrintStream(os, false, StandardCharsets.UTF_8)) {
            svgExporter.export(ps);
            bytes = os.toByteArray();
        }
        var docBuilder = DocumentBuilderFactory.newDefaultInstance().newDocumentBuilder();
        var doc = docBuilder.parse(new ByteArrayInputStream(bytes));
        doc.getDocumentElement().normalize();
        var svg = doc.getDocumentElement();
        var fontFace = (Element) svg.getElementsByTagName("font-face").item(0);
        setAttributes(svg, "width", "12", "height", "16");
        var text = doc.createElement("text");
        setAttributes(text, "fill", "#000000",
                "font-family", fontFace.getAttribute("font-family"),
                "font-size", "16",
                "dominant-baseline", "auto",
                "x", "0",
                "y", "8");
        var tspan = doc.createElement("tspan");
        tspan.setTextContent("a");
        text.appendChild(tspan);
        var line = doc.createElement("line");
        setAttributes(line, "x1", "0", "y1", "8", "x2", "12", "y2", "8", "stroke", "red", "stroke-width", "0.3");
        svg.appendChild(text);
        svg.appendChild(line);
        try (var byteos = new ByteArrayOutputStream()) {
            writeDoc(doc, byteos);
            return byteos.toByteArray();
        }
    }

    private void writeDoc(Document doc, OutputStream fileOs) throws TransformerException {
        var transformer = TransformerFactory.newDefaultInstance().newTransformer();
        var source = new DOMSource(doc);
        var target = new StreamResult(fileOs);
        transformer.transform(source, target);
    }

    void setAttributes(Element element, String... keysAndValues) {
        if (keysAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Should be an even number of keys and values");
        }
        for (int i = 0; i < keysAndValues.length; i += 2) {
            element.setAttribute(keysAndValues[i], keysAndValues[i+1]);
        }
    }
}
