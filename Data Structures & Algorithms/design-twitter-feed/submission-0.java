class Twitter {
    private static int timeStamp = 0;
    Map<Integer, User> users;
    public Twitter() {
        users = new HashMap<Integer, User>();
    }

    public void postTweet(int userId, int tweetId) {
        if (!users.containsKey(userId)) {
            users.put(userId, new User(userId));
        }
        users.get(userId).post(tweetId);
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> newsFeed = new ArrayList<>();
        if (!users.containsKey(userId)) {
            return newsFeed;
        }
        Set<Integer> followedUsers = users.get(userId).followees;
        PriorityQueue<Tweet> priorityQueue =
            new PriorityQueue<>((a, b) -> Integer.compare(b.time, a.time));
        for (Integer followee : followedUsers) {
            Tweet theirTweet = users.get(followee).tweetHead;
            if (theirTweet != null) {
                priorityQueue.offer(theirTweet);
            }
        }

        while (!priorityQueue.isEmpty() && newsFeed.size() < 10) {
            Tweet tweet = priorityQueue.poll();
            newsFeed.add(tweet.id);
            if (tweet.next != null) {
                priorityQueue.offer(tweet.next);
            }
        }
        return newsFeed;
    }

    public void follow(int followerId, int followeeId) {
        if (!users.containsKey(followerId)) {
            users.put(followerId, new User(followerId));
        }
        if (!users.containsKey(followeeId)) {
            users.put(followeeId, new User(followeeId));
        }
        users.get(followerId).follow(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (!users.containsKey(followerId)) {
            return;
        }
        users.get(followerId).unFollow(followeeId);
    }


class User {
    int userId;
    Set<Integer> followees;
    Tweet tweetHead;

    public User(int userId) {
        this.userId = userId;
        this.followees = new HashSet<>();
        follow(userId);
    }

    public void follow(int userId) {
        followees.add(userId);
    }

    public void unFollow(int userId) {
        if (userId != this.userId) {
            followees.remove(userId);
        }
    }

    public void post(int tweetId) {
        Tweet tweet = new Tweet(tweetId);
        tweet.next = tweetHead;
        tweetHead=tweet;
    }
}

class Tweet {
    int id;
    int time;
    Tweet next;

    public Tweet(int id) {
        this.id = id;
        this.time = timeStamp++;
    }
}

}
