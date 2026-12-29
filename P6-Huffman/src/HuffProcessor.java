import java.util.PriorityQueue;

/**
 * Although this class has a history of several years,
 * it is starting from a blank-slate, new and clean implementation
 * as of Fall 2018.
 * <P>
 * Changes include relying solely on a tree for header information
 * and including debug and bits read/written information
 * 
 * @author Owen Astrachan
 *
 * Revise
 */

public class HuffProcessor {

	private class HuffNode implements Comparable<HuffNode> {
		HuffNode left;
		HuffNode right;
		int value;
		int weight;

		public HuffNode(int val, int count) {
			value = val;
			weight = count;
		}
		public HuffNode(int val, int count, HuffNode ltree, HuffNode rtree) {
			value = val;
			weight = count;
			left = ltree;
			right = rtree;
		}

		public int compareTo(HuffNode o) {
			return Integer.compare(weight, o.weight);
		}
	}

	public static final int BITS_PER_WORD = 8;
	public static final int BITS_PER_INT = 32;
	public static final int ALPH_SIZE = (1 << BITS_PER_WORD); 
	public static final int PSEUDO_EOF = ALPH_SIZE;
	public static final int HUFF_NUMBER = 0xface8200;
	public static final int HUFF_TREE  = HUFF_NUMBER | 1;

	private boolean myDebugging = false;
	
	/**
	 * Create a HuffProcessor with debugging off
	 */
	public HuffProcessor() {
		this(false);
	}
	
	/**
	 * Create a HuffProcessor with debugging specified
	 * @param debug true if debugging on, else false
	 */
	public HuffProcessor(boolean debug) {
		myDebugging = debug;
	}

	/**
	 * Compresses a file. Process must be reversible and loss-less.
	 *
	 * @param in
	 *            Buffered bit stream of the file to be compressed.
	 * @param out
	 *            Buffered bit stream writing to the output file.
	 */
	public void compress(BitInputStream in, BitOutputStream out){
		int[] counts = getCounts(in);
		HuffNode root = makeTree(counts);
		in.reset();
		out.writeBits(BITS_PER_INT, HUFF_TREE);
		writeTree(root, out);
		String[] encodings = new String [ALPH_SIZE+1];
		makeEncodings(root, "", encodings);
		writeEncodings(encodings,in,out);
		out.close();
	}

	private int[] getCounts(BitInputStream in){
		
		int[] counts = new int[ALPH_SIZE];
		while (true){
			int val = in.readBits(BITS_PER_WORD);
			if (val == -1) break;
			counts[val]+=1;

		}
	
		return counts;

	}
	private HuffNode makeTree (int[] freq){
		PriorityQueue<HuffNode> pq = new PriorityQueue<>();
			for(int index = 0; index<freq.length; index++) 
			if(freq[index]>0)
			pq.add(new HuffNode(index,freq[index],null,null));

			pq.add(new HuffNode(PSEUDO_EOF,1,null,null)); // account for PSEUDO_EOF having a single occurrence
			while (pq.size() > 1) {
				HuffNode left = pq.remove();
				HuffNode right = pq.remove();
				HuffNode t = new HuffNode(0,left.weight+right.weight,left,right);

			// create new HuffNode t with weight from
			// left.weight+right.weight and left, right subtrees
			pq.add(t);
			}
			HuffNode root = pq.remove();
			return root;
		}

	private void makeEncodings(HuffNode root, String path, String[] encodings){
		if (root.left == null && root.right == null) {
			encodings[root.value] = path;
			return;
		}

		makeEncodings(root.left, path + "0", encodings);
		makeEncodings(root.right, path + "1", encodings);
	}
public void decompress(BitInputStream in, BitOutputStream out){
		int bits = in.readBits(BITS_PER_INT);
		if (bits != HUFF_TREE){
			throw new HuffException("invalid magic number" + bits);

		}
		HuffNode root = readTree(in);
		// Empty input produces a tree containing only PSEUDO_EOF.
		if (isLeaf(root)) {
			if (root.value != PSEUDO_EOF) {
				throw new HuffException("bad input, no PSEUDO_EOF");
			}
			out.close();
			return;
		}
		HuffNode current = root;
		while (true) {
       bits = in.readBits(1);
      if (bits == -1) {
          throw new HuffException("bad input, no PSEUDO_EOF");
      }
      else { 
          if (bits == 0) current = current.left;
          else current = current.right;

          if (current.left == null && current.right == null) {
              if (current.value == PSEUDO_EOF) 
                  break;   // out of loop
              else {
        
				  out.writeBits(BITS_PER_WORD,current.value);
                  current = root; // start back after leaf
              }
          }
      }
  }
		out.close();
	}


private HuffNode readTree(BitInputStream in) {
        int bit = in.readBits(1);
        if (bit == -1) throw new HuffException("unexpected end of tree");
        if (bit == 0) {
                HuffNode left = readTree(in);
                HuffNode right = readTree(in);
                 return new HuffNode(0,0,left,right);
        }
        else {
            int value = in.readBits(BITS_PER_WORD+1);
            if (value < 0 || value > PSEUDO_EOF) {
                throw new HuffException("invalid leaf value: " + value);
            }
            return new HuffNode(value,0,null,null);
        }
  }

private void writeTree(HuffNode root, BitOutputStream out) {
    if (root == null) {
        return;
    }

    if (isLeaf(root)) {
        out.writeBits(1, 1);
        out.writeBits(BITS_PER_WORD + 1, root.value);
    } else {
        out.writeBits(1, 0);
        writeTree(root.left, out);
        writeTree(root.right, out);
    }
}

private boolean isLeaf(HuffNode node) {
    return node.left == null && node.right == null;
}

private void writeEncodings(String[] encodings, BitInputStream in,
                            BitOutputStream out) {
    int value;
    while ((value = in.readBits(BITS_PER_WORD)) != -1) {
        writeCode(encodings[value], out);
    }
    writeCode(encodings[PSEUDO_EOF], out);
}

// Writing one bit at a time also supports codes longer than an int.
private void writeCode(String code, BitOutputStream out) {
    for (int i = 0; i < code.length(); i++) {
        out.writeBits(1, code.charAt(i) - '0');
    }
}
}
