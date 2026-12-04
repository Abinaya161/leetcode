class Twitter {
    Map<Integer, List<int[]>> tweets = new HashMap<>();
    Map<Integer, Set<Integer>> follow = new HashMap<>();
    int time = 0;

    public Twitter() {}

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>())
              .add(new int[]{tweetId, time++});
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a,b) -> b[1] - a[1]);

        Set<Integer> users = new HashSet<>();
        users.add(userId);
        users.addAll(follow.getOrDefault(userId, new HashSet<>()));

        for (int u : users) {
            for (int[] t : tweets.getOrDefault(u, new ArrayList<>())) {
                pq.offer(t);
            }
        }

        List<Integer> res = new ArrayList<>();
        while (!pq.isEmpty() && res.size() < 10)
            res.add(pq.poll()[0]);

        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId != followeeId)
            follow.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        follow.getOrDefault(followerId, new HashSet<>()).remove(followeeId);
    }
}