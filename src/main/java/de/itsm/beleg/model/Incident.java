package de.itsm.beleg.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Incident implements Serializable {

    @JsonProperty("number")
    private String number;
    @JsonProperty("short_description")
    private String shortDescription;
    @JsonProperty("state")
    private String state;
    @JsonProperty("sys_created_on")
    private String sysCreatedOn;


    public Incident() {}


    public Incident(String number, String shortDescription, String state, String sysCreatedOn) {
        this.number = number;
        this.shortDescription = shortDescription;
        this.state = state;
        this.sysCreatedOn = sysCreatedOn;
    }


    public String getNumber() {
        return number;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getState() {
        return state;
    }

    public String getSysCreatedOn() {
        return sysCreatedOn;
    }
}