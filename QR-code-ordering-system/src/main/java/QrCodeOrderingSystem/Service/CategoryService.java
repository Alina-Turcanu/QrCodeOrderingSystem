package QrCodeOrderingSystem.Service;

import QrCodeOrderingSystem.DTO.CategoryRequestDTO;
import QrCodeOrderingSystem.DTO.CategoryResponseDTO;
import QrCodeOrderingSystem.Entities.Category;
import QrCodeOrderingSystem.Entities.Menu;
import QrCodeOrderingSystem.Repositories.CategoryRepository;
import QrCodeOrderingSystem.Repositories.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoryService {

    private MenuRepository menuRepository;
    private CategoryRepository categoryRepository;


    @Autowired
    public CategoryService(MenuRepository menuRepository, CategoryRepository categoryRepository) {
        this.menuRepository = menuRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    public CategoryResponseDTO addCategory(Long menuId, CategoryRequestDTO categoryRequestDTO) {
        Menu menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new RuntimeException("Meniul nu a fost găsit"));

        Category category = new Category();
        category.setName(categoryRequestDTO.getName());
        category.setMenu(menu);
        categoryRepository.save(category);
        return new CategoryResponseDTO(category.getId(),category.getName());
    }


    public void deleteCategory(Long id){
         categoryRepository.deleteById(id);
    }
}
