import java.util.ArrayList;

public class ContentDemo {

    public static void main(String[] args) {

        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Java Basics", 2023, 60, "HD"));
        items.add(new VideoLecture("OOP in Java", 2022, 90, "4K"));

        items.add(new PodcastEpisode("Tech Talk", 2024, 40, "Alex"));
        items.add(new PodcastEpisode("Code Life", 2021, 50, "Maria"));

        int currentYear = java.time.Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(item +
                    " | licenseCost=" +
                    item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads/day: " +
                        d.getMaxDownloadsPerDay());
            }

            System.out.println("----------------------");
        }
    }
}

