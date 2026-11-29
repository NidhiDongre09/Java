public class startswith {
      static class Node{
        Node[] children=new Node[26];
        boolean eow=false;

        Node(){
            for(int i=0;i<26;i++){
                children[i]=null;
            }
        }
    }
    public static void insert(String word){
        Node curr=root;
        for(int level=0;level<word.length();level++){
            int idx=word.charAt(level)-'a';
            if(curr.children[idx]==null){
                curr.children[idx]=new Node(); 
            }
            curr=curr.children[idx];
        }

        curr.eow=true;
    }

    public static boolean startswith(String pre){//O(L)
        Node curr=root;
        for(int level=0;level<pre.length();level++){
            int idx=pre.charAt(level)-'a';
            if(curr.children[idx]==null){
                return false; 
            }
            curr=curr.children[idx];
        }

        return true;
    }
    public static Node root=new Node(); 
    public static void main(String[] args) {
        String words[]={"apple","app","mango","man","woman"};
        String prefix1="app";
        String prefix2="man";

        for(int i=0;i<words.length;i++){
            insert(words[i]);
        }
        System.out.println(startswith(prefix1));
        System.out.println(startswith(prefix2));
    }
}
