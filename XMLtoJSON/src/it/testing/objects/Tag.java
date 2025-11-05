package it.testing.objects;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;

import lombok.Data;

@XmlAccessorType(XmlAccessType.FIELD)
@Data
public class Tag {
	private @XmlAttribute(name = "itemname") String itemName;
	private @XmlAttribute(name = "value") String value;
	private @XmlAttribute(name = "timestamp") String timestamp;
}
