import java.util.*;

class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));

        if (dead.contains("0000")) {
            return -1;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer("0000");
        visited.add("0000");

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                if (current.equals(target)) {
                    return steps;
                }

                for (int j = 0; j < 4; j++) {
                    char[] chars = current.toCharArray();

                    chars[j] = (char) ('0' + (chars[j] - '0' + 1) % 10);
                    String up = new String(chars);

                    chars = current.toCharArray();
                    chars[j] = (char) ('0' + (chars[j] - '0' + 9) % 10);
                    String down = new String(chars);

                    if (!dead.contains(up) && visited.add(up)) {
                        queue.offer(up);
                    }

                    if (!dead.contains(down) && visited.add(down)) {
                        queue.offer(down);
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}