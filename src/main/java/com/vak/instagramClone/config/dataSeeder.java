package com.vak.instagramClone.config;
import com.vak.instagramClone.model.*;
import com.vak.instagramClone.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Component
public class dataSeeder implements CommandLineRunner {
  private final userService userSvc;
  private final postService postSvc;
  private final likeService likeSvc;
  private final followService followSvc;
  private final storyService storySvc;
  private final savedPostService savedSvc;
  private final highlightService highlightSvc;
  private final PasswordEncoder passwordEncoder;
  private final Random random = new Random();
  public dataSeeder(userService userSvc, postService postSvc, likeService likeSvc,
          followService followSvc, storyService storySvc, savedPostService savedSvc,
          highlightService highlightSvc, PasswordEncoder passwordEncoder) {
  this.userSvc = userSvc;
  this.postSvc = postSvc;
  this.likeSvc = likeSvc;
  this.followSvc = followSvc;
  this.storySvc = storySvc;
  this.savedSvc = savedSvc;
  this.highlightSvc = highlightSvc;
  this.passwordEncoder = passwordEncoder;
  }
  @Override
  public void run(String... args) {
  if (!userSvc.findAll().isEmpty()) {
    return;
  }
  List<user> users = createUsers();
  List<post> posts = createPosts(users);
  createFollows(users);
  createLikes(users, posts);
  createStories(users);
  createHighlights(users);
  }
  private List<user> createUsers() {
  List<user> users = new ArrayList<>();
  String[][] userData = {
    {"alexmorgan", "alex@example.com", "Alex Morgan", "Digital Creator | Travel Enthusiast", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=150&h=150&fit=crop"},
    {"jasonlee", "jason@example.com", "Jason Lee", "Photographer | Adventure Seeker", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&h=150&fit=crop"},
    {"emmawilson", "emma@example.com", "Emma Wilson", "Lifestyle Blogger | Coffee Lover", "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=150&h=150&fit=crop"},
    {"michaelbrown", "michael@example.com", "Michael Brown", "Tech Enthusiast | Developer", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=150&h=150&fit=crop"},
    {"sophiadavis", "sophia@example.com", "Sophia Davis", "Artist | Dreamer", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&h=150&fit=crop"},
    {"williamjohnson", "william@example.com", "William Johnson", "Fitness Coach | Health Expert", "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop"},
    {"oliviamartin", "olivia@example.com", "Olivia Martin", "Fashion Designer | Style Icon", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=150&h=150&fit=crop"},
    {"jamesgarcia", "james@example.com", "James Garcia", "Musician | Producer", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=150&h=150&fit=crop"},
    {"isabellasmith", "isabella@example.com", "Isabella Smith", "Food Blogger | Chef", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=150&h=150&fit=crop"},
    {"ethanwilliams", "ethan@example.com", "Ethan Williams", "Nature Lover | Explorer", "https://images.unsplash.com/photo-1519345182560-3f2917c472ef?w=150&h=150&fit=crop"}
  };
  for (String[] data : userData) {
    user u = new user();
    u.setUsername(data[0]);
    u.setEmail(data[1]);
    u.setPassword(passwordEncoder.encode("password123"));
    u.setFullName(data[2]);
    u.setBio(data[3]);
    u.setProfilePicture(data[4]);
    u.setIsVerified(random.nextBoolean() && random.nextBoolean());
    u.setCreatedAt(LocalDateTime.now().minusDays(random.nextInt(365)));
    users.add(userSvc.save(u));
  }
  return users;
  }
  private List<post> createPosts(List<user> users) {
  List<post> posts = new ArrayList<>();
  String[][] postData = {
    {"https://images.unsplash.com/photo-1682687220742-aba13b6e50ba?w=800", "Exploring The Mountains Today", "Swiss Alps"},
    {"https://images.unsplash.com/photo-1682686581498-5e85c7228119?w=800", "Golden Hour Magic", "California"},
    {"https://images.unsplash.com/photo-1469474968028-56623f02e42e?w=800", "Nature At Its Best", "Yosemite"},
    {"https://images.unsplash.com/photo-1447752875215-b2761acb3c5d?w=800", "Forest Adventures", "Oregon"},
    {"https://images.unsplash.com/photo-1433086966358-54859d0ed716?w=800", "Waterfall Wonder", "Iceland"},
    {"https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=800", "Misty Mountains", "Norway"},
    {"https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=800", "Sunlight Through Trees", "Germany"},
    {"https://images.unsplash.com/photo-1475924156734-496f6cac6ec1?w=800", "Peaceful Lake View", "Canada"},
    {"https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=800", "Rolling Hills", "New Zealand"},
    {"https://images.unsplash.com/photo-1501854140801-50d01698950b?w=800", "Green Valley", "Ireland"},
    {"https://images.unsplash.com/photo-1418065460487-3e41a6c84dc5?w=800", "Winter Wonderland", "Finland"},
    {"https://images.unsplash.com/photo-1446329813274-7c9036bd9a1f?w=800", "Desert Sunset", "Arizona"},
    {"https://images.unsplash.com/photo-1482938289607-e9573fc25ebb?w=800", "River Through Mountains", "Colorado"},
    {"https://images.unsplash.com/photo-1465056836041-7f43ac27dcb5?w=800", "Mountain Peak", "Nepal"},
    {"https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800", "Alpine Lake", "Austria"},
    {"https://images.unsplash.com/photo-1559827260-dc66d52bef19?w=800", "Ocean Waves", "Hawaii"},
    {"https://images.unsplash.com/photo-1507400492013-162706c8c05e?w=800", "Tropical Paradise", "Maldives"},
    {"https://images.unsplash.com/photo-1519681393784-d120267933ba?w=800", "Starry Night", "Utah"},
    {"https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=800", "Majestic Peak", "Alaska"},
    {"https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?w=800", "Countryside Beauty", "France"},
    {"https://images.unsplash.com/photo-1493246507139-91e8fad9978e?w=800", "Lake Reflection", "Italy"},
    {"https://images.unsplash.com/photo-1518173946687-a4c036bc9b7c?w=800", "Cherry Blossoms", "Japan"},
    {"https://images.unsplash.com/photo-1490750967868-88aa4486c946?w=800", "Spring Flowers", "Netherlands"},
    {"https://images.unsplash.com/photo-1476514525535-07fb3b4ae5f1?w=800", "Lakeside Cabin", "Sweden"},
    {"https://images.unsplash.com/photo-1504893524553-b855bce32c67?w=800", "Canyon Views", "Grand Canyon"},
    {"https://images.unsplash.com/photo-1540202404-a2f29016b523?w=800", "City Lights", "Tokyo"},
    {"https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=800", "Eiffel Tower", "Paris"},
    {"https://images.unsplash.com/photo-1534430480872-3498386e7856?w=800", "NYC Skyline", "New York"},
    {"https://images.unsplash.com/photo-1513635269975-59663e0ac1ad?w=800", "London Bridge", "London"},
    {"https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=800", "Dubai Nights", "Dubai"},
    {"https://images.unsplash.com/photo-1506973035872-a4ec16b8e8d9?w=800", "Sydney Harbor", "Sydney"},
    {"https://images.unsplash.com/photo-1552832230-c0197dd311b5?w=800", "Colosseum", "Rome"},
    {"https://images.unsplash.com/photo-1555881400-74d7acaacd8b?w=800", "Santorini", "Greece"},
    {"https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9?w=800", "Central Park", "New York"},
    {"https://images.unsplash.com/photo-1499856871958-5b9627545d1a?w=800", "Street Cafe", "Paris"}
  };
  for (String[] data : postData) {
    user author = users.get(random.nextInt(users.size()));
    post p = new post();
    p.setUser(author);
    p.setImageUrl(data[0]);
    p.setCaption(data[1]);
    p.setLocation(data[2]);
    p.setCreatedAt(LocalDateTime.now().minusDays(random.nextInt(30)).minusHours(random.nextInt(24)));
    posts.add(postSvc.save(p));
  }
  return posts;
  }
  private void createFollows(List<user> users) {
  for (user follower : users) {
    for (user following : users) {
    if (!follower.getId().equals(following.getId()) && random.nextDouble() < 0.6) {
      follow f = new follow(follower, following);
      followSvc.save(f);
    }
    }
  }
  }
  private void createLikes(List<user> users, List<post> posts) {
  for (post p : posts) {
    for (user u : users) {
    if (random.nextDouble() < 0.4) {
      like l = new like(u, p);
      likeSvc.save(l);
    }
    }
  }
  }
  private void createStories(List<user> users) {
  String[] storyImages = {
    "https://images.unsplash.com/photo-1504198453319-5ce911bafcde?w=600",
    "https://images.unsplash.com/photo-1469474968028-56623f02e42e?w=600",
    "https://images.unsplash.com/photo-1518173946687-a4c036bc9b7c?w=600",
    "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=600",
    "https://images.unsplash.com/photo-1519681393784-d120267933ba?w=600",
    "https://images.unsplash.com/photo-1682686581498-5e85c7228119?w=600",
    "https://images.unsplash.com/photo-1475924156734-496f6cac6ec1?w=600",
    "https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=600"
  };
  for (int i = 0; i < 6; i++) {
    user author = users.get(i);
    int storyCount = random.nextInt(3) + 1;
    for (int j = 0; j < storyCount; j++) {
    story s = new story();
    s.setUser(author);
    s.setImageUrl(storyImages[random.nextInt(storyImages.length)]);
    s.setCreatedAt(LocalDateTime.now().minusHours(random.nextInt(20)));
    s.setExpiresAt(s.getCreatedAt().plusHours(24));
    storySvc.save(s);
    }
  }
  }
  private void createHighlights(List<user> users) {
  String[] highlightTitles = {"Travel", "Food", "Fitness", "Art", "Music"};
  for (int i = 0; i < 5; i++) {
    user author = users.get(i);
    highlight h = new highlight();
    h.setUser(author);
    h.setTitle(highlightTitles[i]);
    h.setCoverImage("https://images.unsplash.com/photo-1469474968028-56623f02e42e?w=150&h=150&fit=crop");
    highlightSvc.save(h);
  }
  }
}