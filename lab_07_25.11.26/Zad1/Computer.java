package Zad1;

public class Computer {
    private String model;

    public static class Specifications {
        private int ramGb;
        private int diskGb;
        private String processor;

        public Specifications(int ramGb, int diskGb, String processor) {
            this.ramGb = ramGb;
            this.diskGb = diskGb;
            this.processor = processor;
        }

        public void print() {
            System.out.println("Ram: " + ramGb + " Dysk: " + diskGb + " Processor: " + processor);
            // Nie można wywołać model z poziomu Specifications
        }
    }
}
