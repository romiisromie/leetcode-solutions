import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                int prevGroup = group[prev];
                int currGroup = group[curr];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupIndegree[currGroup]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupAdjList = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupAdjList.add(new ArrayList<>(groupGraph.get(i)));
        }

        List<Integer> groupOrder = topoSort(groupAdjList, groupIndegree, m);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            List<Integer> items = groupedItems.get(grp);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == count ? order : Collections.emptyList();
    }
}