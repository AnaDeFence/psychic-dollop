import com.example.mycity.data.Category
import com.example.mycity.data.Place

data class MyCityUiState(
    val currentCategory: Category? = null,   // null = главное меню
    val currentPlace: Place? = null,         // null = список мест
    val places: List<Place> = emptyList(),   // места выбранной категории
)