package edu.fbansept.e4demo26.services.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class GoogleApiResponse {
    private List<Item> items;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Getter
    @Setter
    public static class Item {
        private String title;
        private String link;
        private String snippet;
        private PageMap pagemap;

        @JsonIgnoreProperties(ignoreUnknown = true)
        @Getter
        @Setter
        public static class PageMap {
            private CseImage[] cse_image;

            @JsonIgnoreProperties(ignoreUnknown = true)
            @Getter
            @Setter
            public static class CseImage {
                private String src;
            }

        }
    }
}
