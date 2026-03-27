package com.example.demo.google;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GoogleBook {

        @JsonProperty("kind")
        private String kind;

        @JsonProperty("totalItems")
        private int totalItems;

        @JsonProperty("items")
        private List<Item> items;

        public String getKind() {
                return kind;
        }

        public void setKind(String kind) {
                this.kind = kind;
        }

        public int getTotalItems() {
                return totalItems;
        }

        public void setTotalItems(int totalItems) {
                this.totalItems = totalItems;
        }

        public List<Item> getItems() {
                return items;
        }

        public void setItems(List<Item> items) {
                this.items = items;
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Item {
                @JsonProperty("id")
                private String id;

                @JsonProperty("selfLink")
                private String selfLink;

                @JsonProperty("volumeInfo")
                private VolumeInfo volumeInfo;

                @JsonProperty("searchInfo")
                private SearchInfo searchInfo;

                public Item() {
                }

                public Item(String id, String selfLink, VolumeInfo volumeInfo, SearchInfo searchInfo) {
                        this.id = id;
                        this.selfLink = selfLink;
                        this.volumeInfo = volumeInfo;
                        this.searchInfo = searchInfo;
                }

                public String getId() {
                        return id;
                }

                public void setId(String id) {
                        this.id = id;
                }

                public String getSelfLink() {
                        return selfLink;
                }

                public void setSelfLink(String selfLink) {
                        this.selfLink = selfLink;
                }

                public VolumeInfo getVolumeInfo() {
                        return volumeInfo;
                }

                public void setVolumeInfo(VolumeInfo volumeInfo) {
                        this.volumeInfo = volumeInfo;
                }

                public SearchInfo getSearchInfo() {
                        return searchInfo;
                }

                public void setSearchInfo(SearchInfo searchInfo) {
                        this.searchInfo = searchInfo;
                }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class SearchInfo {
                private String textSnippet;

                public SearchInfo() {
                }

                public SearchInfo(String textSnippet) {
                        this.textSnippet = textSnippet;
                }

                public String getTextSnippet() {
                        return textSnippet;
                }

                public void setTextSnippet(String textSnippet) {
                        this.textSnippet = textSnippet;
                }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class VolumeInfo {
                @JsonProperty("title")
                private String title;

                @JsonProperty("authors")
                private List<String> authors;

                @JsonProperty("publishedDate")
                private String publishedDate;

                @JsonProperty("publisher")
                private String publisher;

                @JsonProperty("pageCount")
                private Integer pageCount;

                @JsonProperty("printType")
                private String printType;

                @JsonProperty("maturityRating")
                private String maturityRating;

                @JsonProperty("categories")
                private List<String> categories;

                @JsonProperty("language")
                private String language;

                @JsonProperty("previewLink")
                private String previewLink;

                @JsonProperty("infoLink")
                private String infoLink;

                public VolumeInfo() {
                }

                public VolumeInfo(String title, List<String> authors, String publishedDate, String publisher,
                                Integer pageCount, String printType, String maturityRating, List<String> categories,
                                String language, String previewLink, String infoLink) {
                        this.title = title;
                        this.authors = authors;
                        this.publishedDate = publishedDate;
                        this.publisher = publisher;
                        this.pageCount = pageCount;
                        this.printType = printType;
                        this.maturityRating = maturityRating;
                        this.categories = categories;
                        this.language = language;
                        this.previewLink = previewLink;
                        this.infoLink = infoLink;
                }

                public String getTitle() {
                        return title;
                }

                public void setTitle(String title) {
                        this.title = title;
                }

                public List<String> getAuthors() {
                        return authors;
                }

                public void setAuthors(List<String> authors) {
                        this.authors = authors;
                }

                public String getPublishedDate() {
                        return publishedDate;
                }

                public void setPublishedDate(String publishedDate) {
                        this.publishedDate = publishedDate;
                }

                public String getPublisher() {
                        return publisher;
                }

                public void setPublisher(String publisher) {
                        this.publisher = publisher;
                }

                public Integer getPageCount() {
                        return pageCount;
                }

                public void setPageCount(Integer pageCount) {
                        this.pageCount = pageCount;
                }

                public String getPrintType() {
                        return printType;
                }

                public void setPrintType(String printType) {
                        this.printType = printType;
                }

                public String getMaturityRating() {
                        return maturityRating;
                }

                public void setMaturityRating(String maturityRating) {
                        this.maturityRating = maturityRating;
                }

                public List<String> getCategories() {
                        return categories;
                }

                public void setCategories(List<String> categories) {
                        this.categories = categories;
                }

                public String getLanguage() {
                        return language;
                }

                public void setLanguage(String language) {
                        this.language = language;
                }

                public String getPreviewLink() {
                        return previewLink;
                }

                public void setPreviewLink(String previewLink) {
                        this.previewLink = previewLink;
                }

                public String getInfoLink() {
                        return infoLink;
                }

                public void setInfoLink(String infoLink) {
                        this.infoLink = infoLink;
                }
        }
}
