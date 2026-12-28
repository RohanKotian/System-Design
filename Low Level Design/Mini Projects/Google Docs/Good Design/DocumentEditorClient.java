import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Interface for document elements
interface DocumentElement{
    public abstract String render();
}

// Concrete implementation for text elements
class TextElement implements DocumentElement{
    private String text;

    public TextElement(String text){
        this.text = text;
    }

    @Override
    public String render(){
        return text;
    }
}

// Concrete implementation for image elements
class ImageElement implements DocumentElement{
    private String imagePath;

    public ImageElement(String imagePath){
        this.imagePath = imagePath;
    }

    @Override
    public String render(){
        return "[Image: " + imagePath + "]";
    }
}

// NewLineElement represents a line break in the document.
class NewLineElement implements DocumentElement{
    @Override
    public String render(){
        return "\n";
    }
}

// TabSpaceElement represents a tab space in the document.
class TabSpaceElement implements DocumentElement{
    @Override
    public String render(){
        return "\t";
    }
}

// Document class responsible for holding a collection of elements
class Document{
    private List<DocumentElement> documentElements = new ArrayList<>();

    public void addElement(DocumentElement element){
        documentElements.add(element);
    }

    // Renders the document by concatenating the render output of all elements.
    public String render(){
        StringBuilder result = new StringBuilder();
        for(DocumentElement element:documentElements){
            result.append(element.render());
        }
        return result.toString();
    }    
}

interface Persistance{
    public void save(String data, String fileName);
}

// FileStorage implementation of Persistence
class SaveToFile implements Persistance{
    @Override
    public void save(String data, String fileName){
        try{
            FileWriter writer = new FileWriter(fileName + ".txt");
            writer.write(data);
            writer.close();

            System.out.println("Document saved to document.txt");
        } catch (IOException e){
            System.out.println("Error unable to open file for writing");
        }
    }
}

// Placeholder DBStorage implementation
class SaveToDatabase implements Persistance{
    @Override
    public void save(String data, String fileName){
        System.out.println("Document saved to Database");
    }
}

// DocumentEditor class managing client interactions
class DocumentEditor{
    private Document document;
    private Persistance storage;
    private String renderedDocument;

    public DocumentEditor(Document document, Persistance storage){
        this.document = document;
        this.storage = storage;
        renderedDocument = "";
    }

    public void addText(String text){
        document.addElement(new TextElement(text));
    }

    public void addImage(String imagePath){
        document.addElement(new ImageElement(imagePath));
    }

    public void addNewLine(){
        document.addElement(new NewLineElement());
    }

    public void addTabSpace(){
        document.addElement(new TabSpaceElement());
    }

    public String renderDocument(){
        if(renderedDocument.isEmpty()) {
            renderedDocument = document.render();
        }
        return renderedDocument;
    }

    public void saveDocument(String fileName){
        storage.save(renderDocument(), fileName);
    }
}

public class DocumentEditorClient {
    public static void main(String[] args) {
        Document document = new Document();
        Persistance persistance = new SaveToFile();

        DocumentEditor editor = new DocumentEditor(document, persistance);

        editor.addText("Hello World");
        editor.addNewLine();
        editor.addText("This is a real-world document editor example.");
        editor.addNewLine();
        editor.addTabSpace();
        editor.addText("Indented text after tab space");        
        editor.addNewLine();
        editor.addImage("picture.jpg");

        // DocumentEditor class managing client interactions
        System.out.println(editor.renderDocument());

        editor.saveDocument("newDocument");
    }
}