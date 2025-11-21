public class bubblesort {
    public static void main(String[] args) {
        int a[]={2,8,6,4,3,1,7};
        int i,j,temp;
        for (i=0;i<a.length;i++){
            for (j=0;j<a.length-i-1;j++){
                if(a[j]>a[j+1]){
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        for (i = 0; i < a.length; i++) {
            System.err.println(a[i]);
            
        }
    }
}
