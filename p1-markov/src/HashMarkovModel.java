import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMarkovModel extends BaseMarkovModel {
    
    public HashMarkovModel() {
    super();
    myMap = new HashMap<List<String>, List<String>>();
}

public HashMarkovModel(int size) {
    super(size);
    myMap = new HashMap<List<String>, List<String>>();
}
    
   public HashMap<List<String>, List<String>> myMap;
     public void processTraining() {
         myMap.clear();
    for (int i = 0; i < myWordSequence.size() - myModelSize; i++) {
        List<String> context =
            List.copyOf(myWordSequence.subList(i, i + myModelSize));

        String follow = myWordSequence.get(i + myModelSize);

        if (!myMap.containsKey(context)) {
            myMap.put(context, new ArrayList<String>());
        }

        myMap.get(context).add(follow);
    }

    }
    public List<String> getFollows(List<String> context) {
        if (myMap.containsKey(context)) {
        return myMap.get(context);
        }
    return new ArrayList<String>();
    }
}
