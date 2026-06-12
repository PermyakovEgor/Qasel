package models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Since;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateProjectRq {

    @SerializedName("title")
    @Expose
    @Since(1.0)
    private String title;
    @SerializedName("code")
    @Expose
    @Since(1.0)
    private String code;
    @SerializedName("description")
    @Expose
    @Since(1.0)
    private String description;
    @SerializedName("access")
    @Expose
    @Since(1.0)
    private String access;
    @SerializedName("group")
    @Expose
    @Since(1.0)
    private String group;
}
