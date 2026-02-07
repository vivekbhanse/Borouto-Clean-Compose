package com.reminder.borutoapp.presentation.screens.welcome


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.reminder.borutoapp.R
import com.reminder.borutoapp.domain.model.OnBoardingPage
import com.reminder.borutoapp.navigation.Screen
import com.reminder.borutoapp.ui.theme.EXTRA_LARGE_PADDING
import com.reminder.borutoapp.ui.theme.PAGING_INDICATOR_SPACING
import com.reminder.borutoapp.ui.theme.PAGING_INDICATOR_WIDTH
import com.reminder.borutoapp.ui.theme.activeIndicatorColor
import com.reminder.borutoapp.ui.theme.buttonBackgroundColor
import com.reminder.borutoapp.ui.theme.descriptionColor
import com.reminder.borutoapp.ui.theme.inactiveIndicatorColor
import com.reminder.borutoapp.ui.theme.titleColor
import com.reminder.borutoapp.ui.theme.welcomeScreenBackgroundColor
import com.reminder.borutoapp.utils.Constants
import org.koin.androidx.compose.koinViewModel

@Composable
@Preview(showBackground = true)
fun WelcomeScreen(
    navController: NavHostController,
    welcomeViewModel: WelcomeViewModel = koinViewModel()
) {
    val pages = listOf(
        OnBoardingPage.First,
        OnBoardingPage.Second,
        OnBoardingPage.Third
    )
    val pagerState = com.google.accompanist.pager.rememberPagerState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colors.welcomeScreenBackgroundColor)
    ) {
        HorizontalPager(
            modifier = Modifier.weight(10f),
            count = Constants.ON_BOARDING_PAGE_COUNT,
            state = pagerState,
            verticalAlignment = Alignment.CenterVertically
        ) { position ->
            PagerScreen(onBoardingPage = pages[position])
        }
        HorizontalPagerIndicator(
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterHorizontally),
            pagerState = pagerState,
            activeColor = MaterialTheme.colors.activeIndicatorColor,
            inactiveColor = MaterialTheme.colors.inactiveIndicatorColor,
            indicatorWidth = PAGING_INDICATOR_WIDTH,
            spacing = PAGING_INDICATOR_SPACING,

            )
        FinishButton(pagerState = pagerState, modifier = Modifier.weight(1f)) {
            welcomeViewModel.saveOnBoardingState(true)
            navController.popBackStack()
            navController.navigate(Screen.Home.route)
        }
    }

}

@Composable
fun PagerScreen(onBoardingPage: OnBoardingPage) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(EXTRA_LARGE_PADDING),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = onBoardingPage.image),
            contentDescription = stringResource(R.string.onboarding_image),
            modifier = Modifier.fillMaxSize(0.5f)
        )
        Text(
            onBoardingPage.title,
            fontSize = MaterialTheme.typography.h4.fontSize,
            color = MaterialTheme.colors.titleColor,
            modifier = Modifier.padding(top = EXTRA_LARGE_PADDING),
            fontWeight = FontWeight.Bold
        )
        Text(
            onBoardingPage.description,
            fontSize = MaterialTheme.typography.subtitle1.fontSize,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colors.descriptionColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = EXTRA_LARGE_PADDING),
        )

    }
}

@Composable
fun FinishButton(
    modifier: Modifier,
    pagerState: com.google.accompanist.pager.PagerState,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .padding(horizontal = EXTRA_LARGE_PADDING)
            .fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(visible = pagerState.currentPage == Constants.LAST_ON_BOARDING_PAGE) {
            Button(
                onClick = onClick,
                modifier = Modifier
                    .padding(horizontal = EXTRA_LARGE_PADDING)
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = MaterialTheme.colors.buttonBackgroundColor,
                )
            ) {
                Text(text = "Finish")
            }
        }
    }
}
