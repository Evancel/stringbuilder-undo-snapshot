import java.util.Stack;

public class MyStringBuilder {

    private StringBuilder builder;
    private final Stack<Snapshot> history = new Stack<>();

    public MyStringBuilder() {
        this.builder = new StringBuilder();
    }

    public MyStringBuilder(String value) {
        this.builder = new StringBuilder(value);
    }

    public MyStringBuilder append(String value) {
        saveSnapshot();
        builder.append(value);
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        saveSnapshot();
        builder.delete(start, end);
        return this;
    }

    public MyStringBuilder insert(int offset, String value) {
        saveSnapshot();
        builder.insert(offset, value);
        return this;
    }

    public MyStringBuilder reverse() {
        saveSnapshot();
        builder.reverse();
        return this;
    }

    public void undo() {
        if (!history.isEmpty()) {
            Snapshot snapshot = history.pop();
            this.builder = new StringBuilder(snapshot.getState());
        }
    }

    private void saveSnapshot() {
        history.push(new Snapshot(builder.toString()));
    }

    @Override
    public String toString() {
        return builder.toString();
    }

    private static class Snapshot {
        private final String state;

        private Snapshot(String state) {
            this.state = state;
        }

        private String getState() {
            return state;
        }
    }
}
