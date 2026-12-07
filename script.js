const choices = ["rock", "paper", "scissors"];
const emoji = {
  rock: "✊",
  paper: "✋",
  scissors: "✌️",
};

let playerScore = 0;
let computerScore = 0;

const playerScoreElement = document.querySelector("#player-score");
const computerScoreElement = document.querySelector("#computer-score");
const resultElement = document.querySelector("#result");
const roundDetailsElement = document.querySelector("#round-details");

function playRound(playerChoice) {
  const computerChoice = choices[Math.floor(Math.random() * choices.length)];
  let outcome;

  if (playerChoice === computerChoice) {
    outcome = "It's a draw!";
  } else if (
    (playerChoice === "rock" && computerChoice === "scissors") ||
    (playerChoice === "paper" && computerChoice === "rock") ||
    (playerChoice === "scissors" && computerChoice === "paper")
  ) {
    playerScore += 1;
    outcome = "You win this round!";
  } else {
    computerScore += 1;
    outcome = "Computer wins this round!";
  }

  playerScoreElement.textContent = playerScore;
  computerScoreElement.textContent = computerScore;
  resultElement.textContent = outcome;
  roundDetailsElement.textContent =
    `You chose ${emoji[playerChoice]} ${playerChoice}; computer chose ${emoji[computerChoice]} ${computerChoice}.`;
}

document.querySelectorAll(".choice").forEach((button) => {
  button.addEventListener("click", () => playRound(button.dataset.choice));
});

document.querySelector("#reset").addEventListener("click", () => {
  playerScore = 0;
  computerScore = 0;
  playerScoreElement.textContent = "0";
  computerScoreElement.textContent = "0";
  resultElement.textContent = "Make your move!";
  roundDetailsElement.textContent = "First to play wins the round.";
});
