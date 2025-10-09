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
            private CseThumbnail[] cse_thumbnail;

            @JsonIgnoreProperties(ignoreUnknown = true)
            @Getter
            @Setter
            public static class CseThumbnail {
                private String src;
                private String width;
                private String height;
            }

        }
    }
}
