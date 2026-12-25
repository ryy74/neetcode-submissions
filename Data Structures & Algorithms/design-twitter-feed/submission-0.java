class Twitter {

    private record Tweet(int tweetId, int ts) {}
    private record Entry(int userId, int index, Tweet tweet) {}
    private Map<Integer, Set<Integer>> following = new HashMap<>();
    private Map<Integer, List<Tweet>> tweets = new HashMap<>();
    private int timestamp = 0;

    public Twitter() {
    }
    
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new Tweet(tweetId, timestamp++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Entry> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.tweet().ts(), a.tweet().ts())
        );

        Set<Integer> followedUsers = new HashSet<>(following.getOrDefault(userId, Set.of()));
        followedUsers.add(userId);

        for (int followedUser : followedUsers) {
            List<Tweet> userTweets = tweets.get(followedUser);

            if (userTweets != null && !userTweets.isEmpty()) {
                pq.offer(new Entry(followedUser, userTweets.size() - 1, userTweets.get(userTweets.size() - 1)));
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!pq.isEmpty() && result.size() < 10) {
            Entry curr = pq.poll();

            result.add(curr.tweet().tweetId());

            if (curr.index() > 0) {
                Tweet nextTweet = tweets.get(curr.userId()).get(curr.index() - 1);
                pq.offer(new Entry(curr.userId(), curr.index() - 1, nextTweet));
            }
        }

        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }

        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> s = following.get(followerId);
        if (s != null) {
            s.remove(followeeId);
        }
    }
}
