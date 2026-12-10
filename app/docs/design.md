
Developer: Megan Macmillan (2408529)

App title: Magpie Sorter

Core functionalities (200)
- The app has multiple screens, including a screen to view collections and screens to update them (basic ui)
- The user can choose to create a collection, manage collections, add items (basic interactivity)
- No data is lost when the screen changes orientation (state management)
- Lazy columns used to display collections and items (lists in ui)
- the app uses view models, ui state and stateflow to control where data goes and what is displayed (state management)
- The can go back from all screens, navigate between add collection, view collections and creating collections (multi screen navigation)
- Collections and items are saved to the user within Firebase and are maintained when the app is closed (internet)
- The user can't create an empty collection, a default name is assigned (error handling)




UI/UX design (250 words)
wireframes
- initial wireframes for main pages can be viewed in the wireframes folder

Compose UI Structure
- Two buttons will be used on the homescreen for the user to begin navigating
- One button for managing collections and another to create a new collection
- Collections will be displayed in a lazy column as cards, as will items within them
- Text feilds will get data for when the user names a collection or adds an item


State hoisting
- The UI compoenets (collectioncard, itemsquarecard etc) are stateless and only display data
- UI uses lambda callbacks for user actions
- When creating a collection or adding an item the input is saved using rememberSaveable (this was so it wasnt lost during recomposition)
- When the submit button is pressed it's then hoisted to the view model


Responsive design
- The app is built firstly for portrait mode and will then be adjusted for landscape, such as
  changing the default number of cards displayed in a row when looking at items




MVVM Architecture & State Management (up to 300 words)
- MagpieViewModel is the only view model. It uses mutablestateflow to hold collections data. This view model also makes it so that data is not lost during orientation changes


Dataflow for creating a collection
1. User taps the button to start a collection, travelling to the createcollection.kt page
2. The viewModel takes the inputted collection and sends to MagpieRepositry
3. MagpieNetworkRepositry adds the inputted collection to the Firebase database using retrofit
4. The viewmodel then updates the collections list with the new collection in it
5. The newly created collection is now displayed and persits when the app is closed


- The model (data layer)
- A firebase repositry is used to store data remotely. This makes it so user collections and items are stored
  when the app is closed. When the app is opened the data is fetched from the repositry as JSON and then this is displayed.


- Schemas
  In firebase the data is stored for each user under their username. To avoid a login page, the username is hardcoded for now though if developed further a username creation feature will be needed.
  Under the username, collections are stored with a unique id. within a collection there can be many items. each item can have the variables: name, condition, location bought, date, price)






- Navigation and Resilience
Primary composable destinations:
- Home (`MagpieScreen.Home`): App home screen (`MagpieHome`)  buttons to start or manage collections.
- Collections (`MagpieScreen.Collections`). Full list view (`Collections`) displaying all user collections in a scrollable list.
- Create Collection (`MagpieScreen.CreateCollection`). Form view (`CreateCollection`) for creating a new collection.
- Collection Detail (`MagpieScreen.CollectionDetail`).  Grid view (`ViewCollectionDetailScreen.kt`) displaying items within the chosen collection
- Add Item (`MagpieScreen.AddItem`).(`AddItemScreen.kt`) for capturing item details
- Item Detail (`MagpieScreen.ItemDetail`). Detailed item screen (`ItemDetailScreen.kt`) displaying all features of the item


State passing
- Collection ID is passed between screens to ensure the right data is displayed. For example
${MagpieScreen.CollectionDetail.name}?collectionId=${clickedCollection.id}" is used to make sure the details for the right collection are displayed when a collection card is clicked


Error handling
- When a collection is giving an empty name it is instead given a place holder "default collection" name
- When creating an item the submission button is unavailable if an item name has not been entered
