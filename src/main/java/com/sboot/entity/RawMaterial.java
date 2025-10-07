//package com.sboot.entity;
//
//import java.util.*;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "RawMaterials")
//public class RawMaterial {
//	
//	
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rw_sequence")
//    @SequenceGenerator(name = "rw_sequence", sequenceName = "rw_sequence", allocationSize = 1)
//    @Column(name = "RWID")
//    private Long rwId;
//    
//    @Column(name = "RWNAME")
//    private String rwName;
//    
//    @Column(name = "RWDESCRIPTION")
//    private String rwDescription;
//    
//    @Column(name = "RWUNITPRICE")
//    private Float rwUnitPrice;
//    
//    @Column(name = "RWQUANTITY")
//    private Integer rwQuantity;
//    
//    @Column(name = "RWIMAGE")
//    private String rwImage;
//
//    @ManyToOne
//    @JoinColumn(name = "SUPPLIERID", referencedColumnName="SUPPLIERId" )
//    private Supplier supplier;
//    
//    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<RawMaterial> rawMaterials = new ArrayList<>();
//
//	public Long getRwId() {
//		return rwId;
//	}
//
//	public void setRwId(Long rwId) {
//		this.rwId = rwId;
//	}
//
//	public String getRwName() {
//		return rwName;
//	}
//
//	public void setRwName(String rwName) {
//		this.rwName = rwName;
//	}
//
//	public String getRwDescription() {
//		return rwDescription;
//	}
//
//	public void setRwDescription(String rwDescription) {
//		this.rwDescription = rwDescription;
//	}
//
//	public Float getRwUnitPrice() {
//		return rwUnitPrice;
//	}
//
//	public void setRwUnitPrice(Float rwUnitPrice) {
//		this.rwUnitPrice = rwUnitPrice;
//	}
//
//	public Integer getRwQuantity() {
//		return rwQuantity;
//	}
//
//	public void setRwQuantity(Integer rwQuantity) {
//		this.rwQuantity = rwQuantity;
//	}
//
//	public String getRwImage() {
//		return rwImage;
//	}
//
//	public void setRwImage(String rwImage) {
//		this.rwImage = rwImage;
//	}
//
//	public Supplier getSupplier() {
//		return supplier;
//	}
//
//	public void setSupplier(Supplier supplier) {
//		this.supplier = supplier;
//	}
//
//	@Override
//	public String toString() {
//		return "RawMaterial [rwId=" + rwId + ", rwName=" + rwName + ", rwDescription=" + rwDescription
//				+ ", rwUnitPrice=" + rwUnitPrice + ", rwQuantity=" + rwQuantity + ", rwImage=" + rwImage + ", supplier="
//				+ supplier + "]";
//	}
//    
//	
//    
//}


package com.sboot.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "RawMaterials")
public class RawMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rw_sequence")
    @SequenceGenerator(name = "rw_sequence", sequenceName = "rw_sequence", allocationSize = 1)
    @Column(name = "RWID")
    private Long rwId;

    @Column(name = "RWNAME")
    private String rwName;

    @Column(name = "RWDESCRIPTION")
    private String rwDescription;

    @Column(name = "RWUNITPRICE")
    private Float rwUnitPrice;

    @Column(name = "RWQUANTITY")
    private Integer rwQuantity;

    @Column(name = "RWIMAGE")
    private String rwImage;

    @ManyToOne
    @JoinColumn(name = "SUPPLIERID", referencedColumnName = "SUPPLIERID")
    @JsonBackReference
    private Supplier supplier;

    public Long getRwId() {
        return rwId;
    }

    public void setRwId(Long rwId) {
        this.rwId = rwId;
    }

    public String getRwName() {
        return rwName;
    }

    public void setRwName(String rwName) {
        this.rwName = rwName;
    }

    public String getRwDescription() {
        return rwDescription;
    }

    public void setRwDescription(String rwDescription) {
        this.rwDescription = rwDescription;
    }

    public Float getRwUnitPrice() {
        return rwUnitPrice;
    }

    public void setRwUnitPrice(Float rwUnitPrice) {
        this.rwUnitPrice = rwUnitPrice;
    }

    public Integer getRwQuantity() {
        return rwQuantity;
    }

    public void setRwQuantity(Integer rwQuantity) {
        this.rwQuantity = rwQuantity;
    }

    public String getRwImage() {
        return rwImage;
    }

    public void setRwImage(String rwImage) {
        this.rwImage = rwImage;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}
