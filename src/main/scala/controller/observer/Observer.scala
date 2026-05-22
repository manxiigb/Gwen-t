package controller.observer

/**
 * Observer interface in the Observer (Publish-Subscribe) design pattern.
 *
 * This trait defines the contract for objects that want to be notified of
 * changes in a Subject. Observers register themselves with a Subject and
 * receive automatic notifications when the Subject's state changes.
 *
 * ## Observer Pattern
 * The Observer pattern enables a one-to-many dependency between objects where:
 * - Multiple observers can subscribe to a single subject
 * - When the subject's state changes, all observers are notified automatically
 * - This promotes loose coupling between the subject and its observers
 *
 * ## Type Parameter
 * @tparam T the type of notification/state that this observer expects to receive
 *           from the subject. This allows type-safe communication between
 *           subjects and observers.
 *
 * @example
 * {{{
 * // Create a concrete observer for game states
 * class GameObserver extends Observer[GameState]:
 *   override def update(subject: Subject[GameState], response: GameState): Unit =
 *     response match
 *       case PlayerTurn => println("It's the player's turn")
 *       case ComputerTurn => println("Computer is playing")
 *       case EndRound => println("Round has ended")
 *
 * // Attach to a subject
 * val gameController = new GameController()
 * val observer = new GameObserver()
 * gameController.attach(observer)
 *
 * // Observer will be notified automatically when state changes
 * gameController.changeState(PlayerTurn)  // Triggers observer.update()
 * }}}
 *
 * @example
 * {{{
 * // Anonymous observer using Scala 3 syntax
 * val consoleObserver = new Observer[String]:
 *   override def update(subject: Subject[String], response: String): Unit =
 *     println(s"Received notification: $response")
 * }}}
 *
 * @see [[Subject]] for the subject interface that observers subscribe to
 * @see [[BaseSubject]] for a concrete implementation of Subject
 */
trait Observer[T] {

  /**
   * Called by the subject when its state changes.
   *
   * This method is invoked automatically by the Subject when `notifyObservers`
   * is called. Implementations should handle the notification appropriately,
   * typically by updating their internal state or performing actions based
   * on the received response.
   *
   * ## Implementation Guidelines
   * - Keep this method fast and non-blocking when possible
   * - Avoid performing lengthy operations that could delay other observers
   * - Handle exceptions gracefully to prevent breaking the notification chain
   * - Don't modify the subject during this call unless carefully designed
   *
   * @param subject the subject that triggered this notification, allowing
   *                the observer to query additional information if needed
   * @param response the new state or notification data from the subject
   */
  def update(subject: Subject[T], response: T): Unit
}