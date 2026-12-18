class AksiText {
    String tipeAksi;
    String konten;

    public AksiText(String tipeAksi, String konten) {
        this.tipeAksi = tipeAksi;
        this.konten = konten;
    }

    @Override
    public String toString() {
        return tipeAksi + " \"" + konten + "\"";
    }
}

class ActionStack {
    private class NodeAksi {
        AksiText data;
        NodeAksi next;

        NodeAksi(AksiText data) {
            this.data = data;
            this.next = null;
        }
    }

    private NodeAksi top;

    public ActionStack() {
        this.top = null;
    }

    public void push(AksiText data) {
        NodeAksi newNode = new NodeAksi(data);
        newNode.next = top;
        top = newNode;
    }

    public AksiText pop() {
        if (isEmpty()) {
            return null;
        }
        AksiText data = top.data;
        top = top.next;
        return data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void clear() {
        top = null;
    }
}

class TextEditor {
    private ActionStack undoStack;
    private ActionStack redoStack;

    public TextEditor() {
        this.undoStack = new ActionStack();
        this.redoStack = new ActionStack();
    }

    public void lakukanAksi(String tipe, String konten) {
        AksiText aksi = new AksiText(tipe, konten);
        undoStack.push(aksi);
        redoStack.clear();
        System.out.println("-> Melakukan aksi: " + aksi);
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("-> [UNDO] Tidak ada aksi untuk dibatalkan.");
            return;
        }
        AksiText aksi = undoStack.pop();
        redoStack.push(aksi);
        System.out.println("-> [UNDO] Membatalkan aksi: " + aksi);
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("-> [REDO] Tidak ada aksi untuk di-redo.");
            return;
        }
        AksiText aksi = redoStack.pop();
        undoStack.push(aksi);
        System.out.println("-> [REDO] Mengaplikasikan kembali: " + aksi);
    }
}

public class SOAL3 {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        System.out.println("--- 1. MELAKUKAN BEBERAPA AKSI TEKS ---");
        editor.lakukanAksi("KETIK", "Halo ");
        editor.lakukanAksi("KETIK", "Dunia!");

        System.out.println("\n--- 2. UJI COBA UNDO ---");
        editor.undo();

        System.out.println("\n--- 3. UJI COBA REDO ---");
        editor.redo();

        System.out.println("\n--- 4. MENGOSONGKAN REDO STACK SAAT AKSI BARU ---");
        editor.undo();
        editor.lakukanAksi("HAPUS", "Halo ");
        editor.redo();
    }
}