/*

{
  "categories": [],
  "created_at": "2020-01-05 13:42:30.480041",
  "icon_url": "https://api.chucknorris.io/img/avatar/chuck-norris.png",
  "id": "dJJ-aV2iQRa5KRDfZm2_Vw",
  "updated_at": "2020-01-05 13:42:30.480041",
  "url": "https://api.chucknorris.io/jokes/dJJ-aV2iQRa5KRDfZm2_Vw",
  "value": "what has 4 teeth and 100 legs? the front row of the collingwood cheersquad. why? because Chuck Norris barracks for st. kilda"
}

 */

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.time.LocalDateTime;

public class ChuckNorris {

    private String[] categories;
    private LocalDateTime created_at;
    private String icon_url;
    private String id;
    private LocalDateTime updated_at;
    private String url;
    private String value;

    public ChuckNorris() {}

    public String[] getCategories() {
        return categories;
    }

    public void setCategories(String[] categories) {
        this.categories = categories;
    }

    @JsonGetter("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    public LocalDateTime getCreatedAt() {
        return created_at;
    }

    @JsonSetter("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    public void setCreatedAt(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    @JsonGetter("icon_url")
    public String getIconURL() {
        return icon_url;
    }

    @JsonSetter("icon_url")
    public void setIconURL(String icon_url) {
        this.icon_url = icon_url;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @JsonGetter("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    public LocalDateTime getUpdatedAt() {
        return updated_at;
    }

    @JsonSetter("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    public void setUpdatedAt(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
