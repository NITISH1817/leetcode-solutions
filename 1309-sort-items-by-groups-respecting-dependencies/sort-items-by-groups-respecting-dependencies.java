
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        for (int i = 0; i < m; i++)
            groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        if (itemOrder.size() != n || groupOrder.size() != m)
            return new int[0];

        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groups.add(new ArrayList<>());

        for (int item : itemOrder)
            groups.get(group[item]).add(item);

        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groups.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int v : graph.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0)
                    q.offer(v);
            }
        }

        return order;
    }
}
