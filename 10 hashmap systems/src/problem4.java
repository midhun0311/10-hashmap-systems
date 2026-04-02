import java.util.*;

class PlagiarismDetector {
    private Map<String, Set<String>> map = new HashMap<>();

    public void index(String id, String text) {
        String[] w = text.split(" ");
        for (int i = 0; i < w.length - 4; i++) {
            String gram = String.join(" ", Arrays.copyOfRange(w, i, i + 5));
            map.computeIfAbsent(gram, k -> new HashSet<>()).add(id);
        }
    }

    public void compare(String text) {
        String[] w = text.split(" ");
        Map<String, Integer> count = new HashMap<>();

        for (int i = 0; i < w.length - 4; i++) {
            String gram = String.join(" ", Arrays.copyOfRange(w, i, i + 5));
            if (map.containsKey(gram)) {
                for (String doc : map.get(gram)) {
                    count.put(doc, count.getOrDefault(doc, 0) + 1);
                }
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        PlagiarismDetector pd = new PlagiarismDetector();

        pd.index("doc1", "this is a sample test document for plagiarism detection");
        pd.compare("this is a sample test document");
    }
}
