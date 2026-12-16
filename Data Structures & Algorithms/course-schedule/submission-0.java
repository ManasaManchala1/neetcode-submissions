class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adjList=new ArrayList<>();
        for(int i=0;i<numCourses;i++) adjList.add(new ArrayList<>());
        int degree[]=new int[numCourses];
        for(int preq[]:prerequisites){
            adjList.get(preq[1]).add(preq[0]);
            degree[preq[0]]++;
        }
        Queue<Integer> queue=new LinkedList<>();
        int completed=0;
        for(int i=0;i<numCourses;i++){
            if(degree[i]==0) queue.offer(i);
        }
        while(!queue.isEmpty()){
            int curr=queue.poll();
            completed++;
            for(int next:adjList.get(curr)){
                degree[next]--;
                if(degree[next]==0) queue.offer(next);
            }
        }
        return completed==numCourses;  
    }
}