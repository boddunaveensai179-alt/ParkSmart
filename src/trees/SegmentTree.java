package trees;

public class SegmentTree {

    int tree[];

    public SegmentTree(int n) {

        tree=new int[4*n];
    }

    public void build(
            int arr[],
            int node,
            int start,
            int end) {

        if(start==end) {

            tree[node]=arr[start];

        } else {

            int mid=(start+end)/2;

            build(arr,2*node,start,mid);

            build(arr,2*node+1,mid+1,end);

            tree[node]=
                    tree[2*node]
                    +
                    tree[2*node+1];
        }
    }
}