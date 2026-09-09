# Live Pub Quiz Scoreboard

Java 21 + gRPC

## Features
- Add teams and submit answers over gRPC
- If first letter of submitted answer matches, 1 point awarded and stored on Scoreboard
- If submitted answer is exact (exact string match), 2 points awarded and stored on Scoreboard
- Tests cover full AddTeam to SubmitAnswer flow using gRPC

## To run
- Run QuizServer.java
- Run PlayerClient.java
- Interact with prompts in client terminal