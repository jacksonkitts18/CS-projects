import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Jackson Kitts
 * @version 0.9 , needs to be updated
 */


public class SimpleMarkovModel extends BaseMarkovModel  {

    public SimpleMarkovModel(int size){
        super(size);
    }

    public SimpleMarkovModel(){
        this(3);
    }

    
    // public List<String> getFollows(List<String> context) {
    // ArrayList<String> follows = new ArrayList<String>();

    // for (int i = 0; i < myWordSequence.size() - myModelSize; i++) {
    //     List<String> possibleContext =
    //         myWordSequence.subList(i, i + myModelSize);

    //     if (possibleContext.equals(context)) {
    //         follows.add(myWordSequence.get(i + myModelSize));

    //     }
    // }

    public List<String> getFollows(List<String> context){
        List<String> ListA = new ArrayList<>();
        for(int start=0; start <= myWordSequence.size()-myModelSize; start += 1){
            if (myWordSequence.subList(start,start+myModelSize).equals(context)) {
                ListA.add(myWordSequence.get(start+myModelSize));
            }
        }
        return ListA;
    }

// }


    public static void main(String[] args) throws IOException {
        SimpleMarkovModel mm = new SimpleMarkovModel(2);
        String dirName = "data/shakespeare";

        int size = 500;
        mm.trainDirectory(dirName);
        System.out.printf("seq size: %d\n",mm.getSequence().size());
        String text = mm.generate(size);

        System.out.printf("size of generated text = %d\n",text.length());
        System.out.printf("# different contexts possible = %d\n",mm.differentContexts());
    }
}
