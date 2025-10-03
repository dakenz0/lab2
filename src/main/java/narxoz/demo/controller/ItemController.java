package narxoz.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import narxoz.demo.repository.Item;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ItemController {

    private List<Item> items = new ArrayList<>();

    public ItemController() {
        items.addAll(List.of(
                new Item(1L, "Macbook m4", "Upgraded camera system: 48 MP main + 48 MP ultra-wide, with Dual Capture to shoot with front and rear cameras simultaneously.", 799.0, "https://cdn.new-brz.net/app/public/models/MLXW3RU-A/large/w/220831140044173208.webp"),
                new Item(2L, "Iphone 17", "Sleek, lightweight, and ultra-portable design.", 1499.0, "https://resources.cdn-kaspi.kz/img/m/p/p24/p88/64170090.png?format=gallery-medium"),
                new Item(3L, "Macbook m1", "Benefits: silent cooling, great energy efficiency, smooth performance for standard tasks.", 800.0, "https://images.satu.kz/169633140_noutbuk-apple-macbook.jpg")
        ));
    }

    @GetMapping("/")
    public String getItems(Model model) {
        model.addAttribute("items", items);
        return "index";
    }

}



