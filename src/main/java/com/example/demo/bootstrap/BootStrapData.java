package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;
    private final InhousePartRepository inhousePartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
        this.inhousePartRepository = inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (partRepository.count() == 0) {

            /* Example of Part Creation
            ***********************************************
            OutsourcedPart o= new OutsourcedPart();
            o.setCompanyName("Western Governors University");
            o.setName("out test");
            o.setInv(5);
            o.setPrice(20.0);
            o.setId(100L);
            outsourcedPartRepository.save(o);
            OutsourcedPart thePart=null;
            List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for(OutsourcedPart part:outsourcedParts){
                if(part.getName().equals("out test"))thePart=part;
            }

            System.out.println(thePart.getCompanyName());
            ************************************************
            */

            InhousePart coins = new InhousePart();
            coins.setName("Coin");
            coins.setMinInv(1);
            coins.setMaxInv(1000000000);
            coins.setInv(100000000);
            coins.setPrice(0.01);
            coins.setId(125878);
            inhousePartRepository.save(coins);

            InhousePart healthPot = new InhousePart();
            healthPot.setName("Health Potion");
            healthPot.setMinInv(1);
            healthPot.setMaxInv(100000);
            healthPot.setInv(10000);
            healthPot.setPrice(.25);
            healthPot.setId(145982);
            inhousePartRepository.save(healthPot);

            InhousePart xpBoost = new InhousePart();
            xpBoost.setName("Experience Boost");
            xpBoost.setMinInv(1);
            xpBoost.setMaxInv(50000);
            xpBoost.setInv(5000);
            xpBoost.setPrice(50.99);
            xpBoost.setId(112345);
            inhousePartRepository.save(xpBoost);

            InhousePart armor = new InhousePart();
            armor.setName("Armor Piece");
            armor.setMinInv(1);
            armor.setMaxInv(50000);
            armor.setInv(125);
            armor.setPrice(250.99);
            armor.setId(154872);
            inhousePartRepository.save(armor);

            InhousePart weapon = new InhousePart();
            weapon.setName("Sword");
            weapon.setMinInv(1);
            weapon.setMaxInv(50000);
            weapon.setInv(300);
            weapon.setPrice(500.99);
            weapon.setId(154857);
            inhousePartRepository.save(weapon);
            }

        List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for (OutsourcedPart part : outsourcedParts) {
            System.out.println(part.getName() + " " + part.getCompanyName());
        }

        if (productRepository.count() == 0) {

            /*
             * Product bicycle= new Product("bicycle",100.0,15);
             * Product unicycle= new Product("unicycle",100.0,15);
             * productRepository.save(bicycle);
             * productRepository.save(unicycle);
             */

            Product grey = new Product(10,"Common", 400.99, 100);
            productRepository.save(grey);

            Product green = new Product(12,"Uncommon", 450.99, 80);
            productRepository.save(green);

            Product blue = new Product(14,"Rare", 600.99, 50);
            productRepository.save(blue);

            Product orange = new Product(16,"Legendary", 850.99, 30);
            productRepository.save(orange);

            Product purple = new Product(20,"Mythic", 1500.99, 10);
            productRepository.save(purple);

        }


        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products" + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts" + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}
