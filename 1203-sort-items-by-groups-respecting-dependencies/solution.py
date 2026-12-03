// 65 ms | 38.4 MB
from collections import defaultdict, deque
from typing import List

class Solution:
    def sortItems(self, n: int, m: int, group: List[int], beforeItems: List[List[int]]) -> List[int]:
        # 1. Assign unique group IDs to ungrouped items (-1)
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        # 2. Build Item Graph and Group Graph
        item_graph = [[] for _ in range(n)]
        item_indegree = [0] * n
        
        group_graph = [[] for _ in range(m)]
        group_indegree = [0] * m

        for curr in range(n):
            for prev in beforeItems[curr]:
                item_graph[prev].append(curr)
                item_indegree[curr] += 1
                
                if group[prev] != group[curr]:
                    group_graph[group[prev]].append(group[curr])
                    group_indegree[group[curr]] += 1

        # Helper function for Kahn's Topological Sort
        def topo_sort(graph: List[List[int]], indegree: List[int]) -> List[int]:
            queue = deque([node for node in range(len(indegree)) if indegree[node] == 0])
            order = []
            while queue:
                curr = queue.popleft()
                order.append(curr)
                for nxt in graph[curr]:
                    indegree[nxt] -= 1
                    if indegree[nxt] == 0:
                        queue.append(nxt)
            return order if len(order) == len(indegree) else []

        # 3. Sort items and groups independently
        item_order = topo_sort(item_graph, item_indegree)
        group_order = topo_sort(group_graph, group_indegree)

        if not item_order or not group_order:
            return []

        # 4. Bucket sorted items by their group, then flatten by group_order
        grouped_items = defaultdict(list)
        for item in item_order:
            grouped_items[group[item]].append(item)

        ans = []
        for g in group_order:
            ans.extend(grouped_items[g])
            
        return ans
        