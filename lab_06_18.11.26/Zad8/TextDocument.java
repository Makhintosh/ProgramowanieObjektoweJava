package Zad8;

public class TextDocument implements ReadWrite {
    private String content = "";

    @Override
    public String read() {
        return content;
    }

    @Override
    public void write(String text) {
        this.content += text;
    }

    @Override
    public void clear() {
        this.content = "";
    }
}
