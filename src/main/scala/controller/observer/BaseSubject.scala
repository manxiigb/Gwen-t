package controller.observer

import scala.collection.mutable

/**
 * Base implementation of the Subject trait in the Observer pattern.
 *
 * This class provides a concrete implementation for managing observers and
 * notifying them of state changes. It maintains a collection of observers
 * and provides methods to attach, detach, and notify them.
 *
 * The class uses a `LinkedHashSet` to preserve the order in which observers
 * are attached while ensuring no duplicates exist.
 *
 * ## Observer Pattern
 * This class follows the classic Observer (Publish-Subscribe) pattern where:
 * - The Subject (this class) maintains a list of observers
 * - Observers can be dynamically attached or detached
 * - When state changes, all observers are notified automatically
 *
 * ## Type Parameter
 * @tparam T the type of notification/state that will be sent to observers
 *
 * @constructor Creates a new BaseSubject with an empty set of observers.
 *              The constructor is protected, meaning this class is designed
 *              to be extended by concrete subject implementations.
 *
 * @example
 * {{{
 * // Extend BaseSubject to create a concrete subject
 * class GameController extends BaseSubject[GameState]:
 *   def changeState(newState: GameState): Unit =
 *     // ... update internal state ...
 *     notifyObservers(newState)  // Notify all attached observers
 *
 * // Create an observer
 * val observer = new Observer[GameState]:
 *   override def update(subject: Subject[GameState], state: GameState): Unit =
 *     println(s"State changed to: $state")
 *
 * // Use the pattern
 * val controller = new GameController()
 * controller.attach(observer)
 * controller.changeState(newGameState)  // Observer is notified automatically
 * }}}
 *
 * @see [[Subject]] for the trait this class implements
 * @see [[Observer]] for the observer interface
 */
class BaseSubject[T] protected extends Subject[T]{

  /**
   * Collection of observers subscribed to this subject.
   *
   * Uses `LinkedHashSet` to:
   * - Maintain insertion order (observers are notified in the order they were attached)
   * - Prevent duplicate observers from being added
   * - Allow efficient add/remove operations
   */
  private val observers: mutable.Set[Observer[T]] =
    mutable.LinkedHashSet.empty[Observer[T]]

  /**
   * Attaches an observer to this subject.
   *
   * Once attached, the observer will receive notifications whenever
   * `notifyObservers` is called. If the observer is already attached,
   * this operation has no effect (no duplicates are added).
   *
   * @param observer the observer to attach to this subject
   */
  override def attach(observer: Observer[T]): Unit =
    observers += observer

  /**
   * Detaches an observer from this subject.
   *
   * After detachment, the observer will no longer receive notifications.
   * If the observer is not currently attached, this operation has no effect.
   *
   * @param observer the observer to detach from this subject
   */
  override def detach(observer: Observer[T]): Unit =
    observers -= observer

  /**
   * Notifies all attached observers of a state change.
   *
   * Iterates through all observers in the order they were attached and
   * calls their `update` method with this subject and the notification.
   *
   * @param notification the state/data to send to all observers
   */
  override def notifyObservers(notification: T): Unit =
    for observer <- observers do observer.update(this, notification)
}