package Zad8;

public class Button {
    private ClickListener listener;

    public void setClickListener(ClickListener listener) {
        this.listener = listener;
    }

    public void click(){
        if (listener != null){
            listener.onClick();
        } else {
            System.out.println("Brak przypisanej akcji");
        }
    }
}
