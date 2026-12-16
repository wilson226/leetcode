class Solution {
    public List<String> removeInvalidParentheses(String s) {
        List<String> result = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        queue.add(s);
        visited.add(s);

        boolean found = false;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String str = queue.poll();

                if (isValid(str)) {
                    result.add(str);
                    found = true;
                }

                if (found) {
                    continue;
                }

                for (int j = 0; j < str.length(); j++) {
                    char ch = str.charAt(j);

                    if (ch != '(' && ch != ')') {
                        continue;
                    }

                    String temp = str.substring(0, j) 
                                + str.substring(j + 1);

                    if (!visited.contains(temp)) {
                        queue.add(temp);
                        visited.add(temp);
                    }
                }
            }

            if (found) {
                break;
            }
        }

        return result;
    }

    public boolean isValid(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                count++;
            } else if (ch == ')') {
                count--;
            }

            if (count < 0) {
                return false;
            }
        }

        return count == 0;
    }
}