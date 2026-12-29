import java.io.*;
import java.util.*;

/**
 * @author Jackson Kitts
 * @date Fall 2026, Compsci 201
 *
 * Find related words via cosine similarity
 * of associated word vectors
 */
public class FindSimilarities {

    private Map<String, double[]> myEmbeddings;

    public FindSimilarities() {
        myEmbeddings = new HashMap<>();
    }

    /**
     * Find n words that are the closest/semantically similar to key.
     */
    public List<WordDouble> getSimilar(String key, int n) {
        if (!myEmbeddings.containsKey(key)) {
            return Collections.emptyList();
        }

        double[] keyVector = myEmbeddings.get(key);
        List<WordDouble> similarities = new ArrayList<>();

        for (String word : myEmbeddings.keySet()) {
            if (!word.equals(key)) {
                double similarity =
                    VectorUtils.cosineSimilarity(keyVector, myEmbeddings.get(word));
                similarities.add(new WordDouble(word, similarity));
            }
        }

        similarities.sort((first, second) ->
            Double.compare(second.measure, first.measure));

        return new ArrayList<>(similarities.subList(0, n));
    }

    /**
     * Read word embeddings from a CSV file.
     */
    public void read(String fileName) throws IOException {
        Scanner input = new Scanner(new File(fileName));

        while (input.hasNextLine()) {
            String line = input.nextLine();
            String[] values = line.split(",");

            String word = values[0].trim();
            double[] vector = new double[values.length - 1];

            for (int i = 1; i < values.length; i++) {
                vector[i - 1] = Double.parseDouble(values[i].trim());
            }

            myEmbeddings.put(word, vector);
        }

        input.close();
    }

    public static void main(String[] args) throws IOException {
        FindSimilarities rpp = new FindSimilarities();
        rpp.read("data/w2vemo.csv");
        System.out.println(rpp.getSimilar("worried", 3));
    }
}