public class p186{
    private final static int SIZE=10;
    private int[] arr=new int[SIZE];

    public p186(){
        for(int i=0;i<SIZE;i++){
            arr[i]=i;
        }
    }

    public void info(){
        InsideIterator iterator=new InsideIterator();
        while(iterator.isLast()) {
            System.out.println(iterator.getLast()+" ");
        }
    }

    private class InsideIterator{
        private int next=0;
        public boolean isLast(){
            return (next<=SIZE-1);
        }

        public String getLast(){
            int val=arr[next];
            String result="";
            if(val%2!=0){
                result=val+"";
            }
            next++;
            return result;
        }
    }
}

