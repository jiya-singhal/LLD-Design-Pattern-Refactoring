import com.example.profiles.*;

public class TryIt {
    public static void main(String[] args) {
        ProfileService svc = new ProfileService();

        UserProfile p = svc.createMinimal("u1", "a@b.com");
        System.out.println("Profile email: " + p.getEmail());

        UserProfile q = new UserProfile.Builder("u2", "x@y.com")
                .displayName("Alice Wonderland")
                .twitter("@alice")
                .marketingOptIn(true)
                .build();

        System.out.println("User: " + q.getDisplayName() + ", twitter=" + q.getTwitter());
    }
}
