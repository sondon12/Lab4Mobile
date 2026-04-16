package com.example.mycity
import com.example.mycity.databinding.ActivityMainBinding
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.navigation.ui.setupWithNavController
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.navOptions
import android.os.Bundle
import android.view.View
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfiguration: AppBarConfiguration
    private var currentDrawerItemId: Int = R.id.drawer_home

    private val isTablet: Boolean
        get() = resources.configuration.smallestScreenWidthDp >= 600

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHostFragment.navController

        configureLayoutForScreenSize()
        setupAppBar(navController)
        setupBottomNavigation(navController)
        setupDrawerNavigation(navController)
        restoreUiState(savedInstanceState)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            currentDrawerItemId = when (destination.id) {
                R.id.homeFragment -> R.id.drawer_home
                R.id.categoriesFragment -> R.id.drawer_categories
                R.id.aboutFragment -> R.id.drawer_about
                R.id.authorsFragment -> R.id.drawer_authors
                else -> currentDrawerItemId
            }

            binding.navigationView.setCheckedItem(currentDrawerItemId)

            if (!isTablet) {
                val selectedBottomItem = when (destination.id) {
                    R.id.homeFragment -> R.id.homeFragment
                    R.id.categoriesFragment,
                    R.id.categoryFragment,
                    R.id.detailsFragment -> R.id.categoriesFragment
                    R.id.aboutFragment -> R.id.aboutFragment
                    R.id.authorsFragment -> R.id.authorsFragment
                    else -> View.NO_ID
                }

                if (selectedBottomItem != View.NO_ID) {
                    binding.bottomNav.menu.findItem(selectedBottomItem)?.isChecked = true
                }
            }
        }
    }

    private fun configureLayoutForScreenSize() {
        if (isTablet) {
            binding.bottomNav.visibility = View.GONE
            binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_OPEN)
        } else {
            binding.bottomNav.visibility = View.VISIBLE
            binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
        }
    }

    private fun setupAppBar(navController: NavController) {
        val topLevelDestinations = setOf(
            R.id.homeFragment,
            R.id.categoriesFragment,
            R.id.aboutFragment,
            R.id.authorsFragment
        )

        appBarConfiguration = if (isTablet) {
            AppBarConfiguration(topLevelDestinations)
        } else {
            AppBarConfiguration(topLevelDestinations, binding.drawerLayout)
        }

        setupActionBarWithNavController(navController, appBarConfiguration)
    }
private fun setupBottomNavigation(navController: NavController) {
    binding.bottomNav.setOnItemSelectedListener { menuItem ->
        val destinationId = when (menuItem.itemId) {
            R.id.homeFragment -> R.id.homeFragment
            R.id.categoriesFragment -> R.id.categoriesFragment
            R.id.aboutFragment -> R.id.aboutFragment
            R.id.authorsFragment -> R.id.authorsFragment
            else -> return@setOnItemSelectedListener false
        }
        if (navController.currentDestination?.id == destinationId) {
            return@setOnItemSelectedListener true
        }
        if (destinationId == R.id.homeFragment) {
            navController.popBackStack(R.id.homeFragment, inclusive = false)
        } else {
            navController.navigate(destinationId)
        }

        true
    }
}

    private fun setupDrawerNavigation(navController: NavController) {
        binding.navigationView.setNavigationItemSelectedListener { item ->
            currentDrawerItemId = item.itemId

            when (item.itemId) {
                R.id.drawer_home -> navigateToTopLevel(navController, R.id.homeFragment)
                R.id.drawer_categories -> navigateToTopLevel(navController, R.id.categoriesFragment)
                R.id.drawer_attractions -> navigateToCategory(navController, "attractions")
                R.id.drawer_parks -> navigateToCategory(navController, "parks")
                R.id.drawer_coffee -> navigateToCategory(navController, "coffee")
                R.id.drawer_malls -> navigateToCategory(navController, "malls")
                R.id.drawer_about -> navigateToTopLevel(navController, R.id.aboutFragment)
                R.id.drawer_authors -> navigateToTopLevel(navController, R.id.authorsFragment)
            }

            if (!isTablet) {
                binding.drawerLayout.closeDrawer(GravityCompat.START)
            }

            true
        }
    }

private fun navigateToTopLevel(navController: NavController, destinationId: Int) {
    if (destinationId == R.id.homeFragment) {
        navController.popBackStack(R.id.homeFragment, inclusive = false)
    } else {
        navController.navigate(destinationId)
    }
}

    private fun navigateToCategory(navController: NavController, categoryId: String) {
        navController.navigate(
            R.id.categoryFragment,
            bundleOf("categoryId" to categoryId),
            navOptions {
                launchSingleTop = true
            }
        )
    }

    private fun restoreUiState(savedInstanceState: Bundle?) {
        currentDrawerItemId = savedInstanceState?.getInt(KEY_DRAWER_ITEM_ID, R.id.drawer_home)
            ?: R.id.drawer_home
        binding.navigationView.setCheckedItem(currentDrawerItemId)

        if (!isTablet) {
            savedInstanceState?.getInt(KEY_BOTTOM_ITEM_ID)?.let { bottomItemId ->
                binding.bottomNav.selectedItemId = bottomItemId
            }

            if (savedInstanceState?.getBoolean(KEY_IS_DRAWER_OPEN) == true) {
                binding.drawerLayout.openDrawer(GravityCompat.START)
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_DRAWER_ITEM_ID, currentDrawerItemId)
        outState.putInt(KEY_BOTTOM_ITEM_ID, binding.bottomNav.selectedItemId)
        outState.putBoolean(
            KEY_IS_DRAWER_OPEN,
            binding.drawerLayout.isDrawerOpen(GravityCompat.START)
        )
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHostFragment.navController
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    private companion object {
        const val KEY_BOTTOM_ITEM_ID = "bottom_item_id"
        const val KEY_DRAWER_ITEM_ID = "drawer_item_id"
        const val KEY_IS_DRAWER_OPEN = "drawer_open"
    }
}
