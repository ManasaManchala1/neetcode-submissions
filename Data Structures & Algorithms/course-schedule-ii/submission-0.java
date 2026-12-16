class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adjList=new ArrayList<>();
        int result[]=new int[numCourses];
        for(int i=0;i<numCourses;i++) adjList.add(new ArrayList<>());
        int degree[]=new int[numCourses];
        for(int preq[]:prerequisites){
            adjList.get(preq[1]).add(preq[0]);
            degree[preq[0]]++;
        }
        Queue<Integer> queue=new LinkedList<>();
        int index=0;
        for(int i=0;i<numCourses;i++){
            if(degree[i]==0){
                queue.offer(i);
            }
        }
        while(!queue.isEmpty()){
            int curr=queue.poll();
            result[index++]=curr;
            for(int next:adjList.get(curr)){
                degree[next]--;
                if(degree[next]==0){
                    queue.offer(next);
                }
            }
        }
        return index == numCourses ? result : new int[0];
        
    }
}