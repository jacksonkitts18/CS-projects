import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class HashListAutocomplete implements Autocompletor {

    public HashListAutocomplete(String[] terms, double[] weights) {
    	if (terms == null || weights == null) {
			throw new NullPointerException("One or more arguments null");
		}
		
		initialize(terms,weights);
	}
    

    @Override
    public List<Term> topMatches(String prefix, int k) {
       if (prefix.length() > MAX_PREFIX) {
        prefix = prefix.substring(0, MAX_PREFIX);
    }
    if (!myMap.containsKey(prefix)) {
        return new ArrayList<>();
    }
    List<Term> all = myMap.get(prefix);
    List<Term> list = all.subList(0, Math.min(k, all.size()));
    return list;
    }

    private static final int MAX_PREFIX = 10;
        private Map<String, List<Term>> myMap;
        private int mySize;
    @Override
    
    public void initialize(String[] terms, double[] weights) {
    myMap = new HashMap<>();
    for (int i = 0; i < terms.length; i++) {
        Term t = new Term(terms[i], weights[i]);
        for (int len = 0; len <= Math.min(MAX_PREFIX, terms[i].length()); len++) {
            String prefix = terms[i].substring(0, len);
            if (!myMap.containsKey(prefix)) {
                myMap.put(prefix, new ArrayList<>());
            }
            myMap.get(prefix).add(t);
        }
    }

    for (List<Term> list : myMap.values()) {
        Collections.sort(list, Comparator.comparing(Term::getWeight).reversed());
    }
}

	
   
    
    

    @Override
   public int sizeInBytes() {
    if (mySize == 0) {
        for (String key : myMap.keySet()) {
            mySize += BYTES_PER_CHAR * key.length();
        }
        List<Term> all = myMap.get("");
        if (all != null) {
            for (Term t : all) {
                mySize += BYTES_PER_CHAR * t.getWord().length() + BYTES_PER_DOUBLE;
            }
        }
    }
    return mySize;
}
}

