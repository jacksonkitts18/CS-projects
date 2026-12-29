 public class LinkStrand implements IDnaStrand
{
    public LinkStrand(String s) {
		initialize(s);
	}
    public LinkStrand(){
		this("");
	}

    private class Node {
      String info;
      Node next;
        Node (String s){
        info = s;
    }
        Node (String x, Node node){
        info = x;
        next = node;
    }
    }

    @Override
    public String toString() {
    StringBuilder s = new StringBuilder();
    Node n = myFirst;
    while (n != null){
        s.append(n.info);
        n = n.next;
    
        
    }
    return s.toString();

    }


   

     
private Node myFirst, myLast;
    private long mySize;
    private int myAppends;
    private int myIndex;
    private Node myCurrent;
    private int myLocalIndex;
       

    @Override
    public long size() {
        return mySize;
    
    }

    @Override
    public void initialize(String source) {
    myFirst = new Node(source);
    myLast = myFirst;
    mySize = source.length();
    myAppends = 0;
    myIndex = 0;
    myCurrent = myFirst;
    myLocalIndex = 0;
}

    @Override
    public IDnaStrand getInstance(String source) {
        return new LinkStrand(source);
        
        
    }

    @Override
    public IDnaStrand append(String dna) {
       myLast.next = new Node (dna);
       myLast = myLast.next;
    mySize += dna.length();
       myAppends++;
		return this;
       

    }

    @Override
    public IDnaStrand reverse() {
    
    LinkStrand reversed = new LinkStrand("");

   
    reversed.myFirst = null;
    reversed.myLast = null;

    Node curr = myFirst;

    while (curr != null) {
        String flippedString =
            new StringBuilder(curr.info).reverse().toString();

       
        Node newNode = reversed.new Node(flippedString, reversed.myFirst);
        reversed.myFirst = newNode;

    
        if (reversed.myLast == null) {
            reversed.myLast = newNode;
        }

        curr = curr.next;
    }

    reversed.mySize = mySize;
    reversed.myAppends = myAppends;
    reversed.myIndex = 0;
    reversed.myCurrent = reversed.myFirst;
    reversed.myLocalIndex = 0;

    return reversed;

        
    }

    @Override
    public int getAppendCount() {
       return myAppends;
    
    }

   @Override
public char charAt(int index) {
    if (index < 0 || index >= mySize) {
        throw new IndexOutOfBoundsException("invalid index: " + index);
    }

    if (index < myIndex) {
        myIndex = 0;
        myCurrent = myFirst;
        myLocalIndex = 0;
    }

    while (myLocalIndex >= myCurrent.info.length()) {
        myCurrent = myCurrent.next;
        myLocalIndex = 0;
    }

    while (myIndex < index) {
        myIndex++;
        myLocalIndex++;

        if (myLocalIndex >= myCurrent.info.length()) {
            myCurrent = myCurrent.next;
            myLocalIndex = 0;
        }
    }

    return myCurrent.info.charAt(myLocalIndex);
}

}