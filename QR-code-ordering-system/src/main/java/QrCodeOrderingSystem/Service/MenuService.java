package QrCodeOrderingSystem.Service;

import QrCodeOrderingSystem.DTO.MenuRequestDTO;
import QrCodeOrderingSystem.DTO.MenuResponseDTO;
import QrCodeOrderingSystem.Entities.Menu;
import QrCodeOrderingSystem.Entities.Restaurant;
import QrCodeOrderingSystem.Repositories.MenuRepository;
import QrCodeOrderingSystem.Repositories.RestaurantRepository;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MenuService {

    private final MenuRepository menuRepository;
    private final RestaurantRepository restaurantRepository;
    private final QrCodeService qrCodeService;


    @Autowired
    public MenuService(MenuRepository menuRepository, RestaurantRepository restaurantRepository, QrCodeService qrCodeService) {
        this.menuRepository = menuRepository;
        this.restaurantRepository = restaurantRepository;
        this.qrCodeService = qrCodeService;
    }

    @Transactional
    public MenuResponseDTO addMenu(MenuRequestDTO menuRequestDTO) {
        Restaurant restaurant=restaurantRepository.findById(menuRequestDTO.getRestaurantId()).orElseThrow(()->new RuntimeException("Restaurantul nu a fost gasit"));
        Menu menu = new Menu();
        menu.setName(menuRequestDTO.getName());
        menu.setRestaurant(restaurant);
        menu = menuRepository.save(menu);

        String qrText = "http://localhost:8080/api/menus/" + menu.getId();
        String qrPath = qrCodeService.generateAndSaveQrCode(qrText, menu.getId());
        menu.setQrCodePath(qrPath);

        menuRepository.save(menu);

        return MenuResponseDTO.fromEntity(menu);
    }

    @Transactional
    public MenuResponseDTO getMenu(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meniu inexistent"));

        return MenuResponseDTO.fromEntity(menu);
    }


    public void deleteMenu(Long id){
        menuRepository.deleteById(id);
    }

@Transactional
    public Resource getMenuQrCode( Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meniul nu a fost găsit"));

        if (menu.getQrCodePath() == null) {
            throw new RuntimeException("Codul QR nu a fost generat pentru acest meniu.");
        }
        Resource resource = qrCodeService.loadQrCodeAsResource(menu.getQrCodePath());

        return resource;
    }


}

